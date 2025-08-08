package vmware.samples.common;

import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.FileEntity;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.util.EntityUtils;

public class HttpClient {
   private final PoolingHttpClientConnectionManager connectionManager;
   private CloseableHttpClient client;

   public HttpClient(boolean infiniteSocketTimeout) {
      try {
         SSLContext sslContext = SSLContext.getInstance("SSL");
         sslContext.init((KeyManager[])null, new TrustManager[]{new X509TrustManager() {
            public X509Certificate[] getAcceptedIssuers() {
               return null;
            }

            public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
            }

            public void checkClientTrusted(X509Certificate[] arg0, String arg1) throws CertificateException {
            }
         }}, new SecureRandom());
         Registry<ConnectionSocketFactory> socketFactoryRegistry = RegistryBuilder.<ConnectionSocketFactory>create().register("https", new SSLConnectionSocketFactory(sslContext)).build();
         this.connectionManager = new PoolingHttpClientConnectionManager(socketFactoryRegistry);
         this.connectionManager.setDefaultMaxPerRoute(500);
         this.connectionManager.setMaxTotal(600);
         RequestConfig config = RequestConfig.custom().setConnectTimeout(5000).setConnectionRequestTimeout(5000).setSocketTimeout(infiniteSocketTimeout ? -1 : '\uea60').build();
         HttpClientBuilder clientBuilder = HttpClientBuilder.create();
         clientBuilder.setConnectionManager(this.connectionManager);
         clientBuilder.setDefaultRequestConfig(config);
         this.client = clientBuilder.build();
      } catch (Exception var6) {
         throw new RuntimeException(var6);
      }
   }

   public void upload(File file, String url) {
      this.upload(file, 0L, file.length(), url, (Header)null);
   }

   public void upload(File file, long startByte, long endByte, String url, Header header) {
      HttpPut httpPut = new HttpPut(url);

      try {
         BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
         long fileSize = file.length();
         new InputStreamEntity(bufferedInputStream, fileSize);
         if (startByte != 0L || endByte != file.length()) {
            InputStreamEntity inputStreamRequestEntity = new InputStreamEntity(bufferedInputStream, endByte - startByte + 1L);
            httpPut.setHeader("Content-Range", "bytes" + Long.toString(startByte) + "-" + Long.toString(endByte) + "/" + Long.toString(fileSize));
            inputStreamRequestEntity.setChunked(true);
         }

         FileEntity fileEntity = new FileEntity(file);
         httpPut.setEntity(fileEntity);
         HttpResponse httpResponse = this.executeRequest(httpPut);
         this.validateResponse(httpResponse, 200);
      } catch (FileNotFoundException var15) {
         throw new RuntimeException("FileNotFoundException for file" + file.getName(), var15);
      } catch (IOException var16) {
         throw new RuntimeException("Failed to upload due to IOException!" + file.getName(), var16);
      } catch (RuntimeException var17) {
         httpPut.abort();
         throw var17;
      }
   }

   public InputStream downloadFile(String url) {
      try {
         new URL(url);
      } catch (MalformedURLException var8) {
         throw new RuntimeException("Invalid Url!", var8);
      }

      HttpGet httpGet = new HttpGet(url);

      try {
         HttpResponse httpResponse = this.client.execute(httpGet);
         HttpEntity responseEntity = httpResponse.getEntity();
         InputStream inputStream = null;
         if (responseEntity != null) {
            inputStream = responseEntity.getContent();
         }

         this.validateResponse(httpResponse, 200);
         return inputStream;
      } catch (IOException var6) {
         throw new RuntimeException("Failed to get url contents", var6);
      } catch (RuntimeException var7) {
         httpGet.abort();
         throw var7;
      }
   }

   public String getFile(String url, String filename) throws IOException {
      try {
         new URL(url);
      } catch (MalformedURLException var9) {
         throw new RuntimeException("Invalid Url!", var9);
      }

      HttpGet httpGet = new HttpGet(url);

      try {
         HttpResponse httpResponse = this.client.execute(httpGet);
         HttpEntity responseEntity = httpResponse.getEntity();
         String response = new String();
         if (responseEntity != null) {
            response = EntityUtils.toString(responseEntity);
         }

         createFile(filename, response);
         return response;
      } catch (IOException var7) {
         throw new RuntimeException("Failed to get url contents", var7);
      } catch (RuntimeException var8) {
         httpGet.abort();
         throw var8;
      }
   }

   private static void createFile(String outfile, String content) throws IOException {
      FileOutputStream fileoutputstream = new FileOutputStream(outfile);
      DataOutputStream dataoutputstream = new DataOutputStream(fileoutputstream);
      dataoutputstream.writeBytes(content);
      dataoutputstream.flush();
      dataoutputstream.close();
   }

   private HttpResponse executeRequest(HttpUriRequest httpRequest) throws IOException, ClientProtocolException {
      int retries = 3;
      boolean shouldBreak = true;
      CloseableHttpResponse response = null;

      while(retries-- >= 0) {
         try {
            response = this.client.execute(httpRequest);
         } catch (SSLHandshakeException var9) {
            System.out.println(var9.getMessage());
            if (retries <= 0) {
               shouldBreak = true;
               throw new RuntimeException("Failed to login", var9);
            }

            shouldBreak = false;

            try {
               Thread.sleep(1000L);
            } catch (InterruptedException var8) {
               throw new RuntimeException("Failed to login", var8);
            }
         } catch (EOFException var10) {
            System.out.println(var10.getMessage());
            if (retries <= 0) {
               shouldBreak = true;
               throw new RuntimeException("Failed to login", var10);
            }

            shouldBreak = false;

            try {
               Thread.sleep(1000L);
            } catch (InterruptedException var7) {
               throw new RuntimeException("Failed to login", var7);
            }
         } catch (FileNotFoundException var11) {
            throw var11;
         } catch (IOException var12) {
            throw var12;
         } catch (RuntimeException var13) {
            throw var13;
         }

         if (shouldBreak) {
            break;
         }
      }

      return response;
   }

   private void validateResponse(HttpResponse response, int statusCode) {
      int actualStatusCode = response.getStatusLine().getStatusCode();
      if (actualStatusCode != statusCode) {
         String errorMessage = "Invalid return code! Expected: " + statusCode + " Actual: " + actualStatusCode + "; ";
         RuntimeException restEx = new RuntimeException(errorMessage);
         if (response.getEntity() != null && response.getEntity().getContentLength() != 0L) {
            System.out.println("Lets do something here");
         }

         throw new RuntimeException(errorMessage, restEx);
      }
   }
}
