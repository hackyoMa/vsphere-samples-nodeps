package com.vmware.vapi.internal.saml;

import com.vmware.vapi.internal.saml.exception.ParserException;
import com.vmware.vapi.saml.SamlToken;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Node;
import org.w3c.dom.ls.LSInput;
import org.w3c.dom.ls.LSResourceResolver;
import org.xml.sax.SAXException;

public final class Util {
   private static Logger getLog() {
      return LoggerFactory.getLogger(Util.class);
   }

   public static String serializeToString(Node content) throws ParserException {
      TransformerFactory tf = TransformerFactory.newInstance();
      StringWriter writer = new StringWriter();

      try {
         Transformer trans = tf.newTransformer();
         trans.setOutputProperty("omit-xml-declaration", "yes");
         trans.transform(new DOMSource(content), new StreamResult(writer));
      } catch (TransformerException var5) {
         String message = "Error while serializing Node to String";
         getLog().error(message);
         throw new ParserException(message, var5);
      }

      return writer.toString();
   }

   public static String createRedactedDescription(SamlToken token) {
      return String.format("%s [subject=%s, groups=%s, delegactionChain=%s, startTime=%s, expirationTime=%s, renewable=%s, delegable=%s, isSolution=%s,confirmationType=%s]", token.getClass().getSimpleName(), getTokenSubjectForLog(token), token.getGroupList(), token.getDelegationChain(), token.getStartTime(), token.getExpirationTime(), token.isRenewable(), token.isDelegable(), token.isSolution(), token.getConfirmationType());
   }

   static String getTokenSubjectForLog(SamlToken token) {
      String tokenSubject = null;
      if (token != null) {
         if (token.getSubject() != null) {
            tokenSubject = token.getSubject().toString();
         } else if (token.getSubjectNameId() != null) {
            tokenSubject = token.getSubjectNameId().toString();
         }
      }

      if (tokenSubject == null) {
         tokenSubject = "NULL";
      }

      return tokenSubject;
   }

   public static Schema loadXmlSchemaFromResource(ClassLoader theClassLoader, String resourceLocation, String resourceName) throws IllegalArgumentException, SAXException {
      try {
         getLog().debug("loadXmlSchemaFromResource([{}], [{}], [{}])", theClassLoader.getClass().getName(), resourceLocation, resourceName);
         Util.ClassLoaderResourceProvider resourceProvider = new Util.ClassLoaderResourceProvider(theClassLoader, resourceLocation);

         Schema var4;
         try {
            var4 = loadXmlSchemaFromResource((Util.IResourceProvider)resourceProvider, resourceName);
         } finally {
            resourceProvider.close();
         }

         return var4;
      } catch (IOException var9) {
         throw new IllegalArgumentException(var9.getMessage(), var9);
      }
   }

   public static Schema loadXmlSchemaFromResource(Class<?> theClass, String resourceName) throws IllegalArgumentException, SAXException {
      try {
         getLog().debug((String)"loadXmlSchemaFromResource([{}], [{}])", (Object)theClass.getName(), (Object)resourceName);
         Util.ClassResourceProvider resourceProvider = new Util.ClassResourceProvider(theClass, resourceName);

         Schema var3;
         try {
            var3 = loadXmlSchemaFromResource((Util.IResourceProvider)resourceProvider, resourceName);
         } finally {
            resourceProvider.close();
         }

         return var3;
      } catch (IOException var8) {
         throw new IllegalArgumentException(var8.getMessage(), var8);
      }
   }

   private Util() {
   }

   private static Schema loadXmlSchemaFromResource(Util.IResourceProvider resourceProvider, String resourceName) throws IllegalArgumentException, SAXException {
      Util.ResourceResolver resolver = new Util.ResourceResolver(resourceProvider);
      InputStream is = resourceProvider.getResource(resourceName);
      if (is == null) {
         String message = String.format("Schema resource `%s' is missing.", resourceName);
         IllegalArgumentException e = new IllegalArgumentException(message);
         getLog().error((String)message, (Throwable)e);
         throw e;
      } else {
         getLog().debug("Resources's [{}] InputStream type is: [{};{}]", resourceName, is.getClass().getName(), is.toString());
         SchemaFactory sf = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
         sf.setResourceResolver(resolver);
         Source schemaSource = new StreamSource(is);
         Schema schema = sf.newSchema(schemaSource);
         return schema;
      }
   }

   private static class ResourceResolver implements LSResourceResolver {
      private final Util.IResourceProvider _resourceProvider;

      public ResourceResolver(Util.IResourceProvider resourceProvider) {
         ValidateUtil.validateNotNull(resourceProvider, "resourceProvider");
         this._resourceProvider = resourceProvider;
      }

      public LSInput resolveResource(String type, String namespaceURI, String publicId, String systemId, String baseURI) {
         InputStream resourceAsStream = this._resourceProvider.getResource(systemId);
         if (resourceAsStream == null) {
            Util.getLog().debug((String)"Resource [{}] being resolved is null.", (Object)systemId);
         } else {
            Util.getLog().debug("Resources's [{}] InputStream type is: [{};{}]", systemId, resourceAsStream.getClass().getName(), resourceAsStream.toString());
         }

         return new Util.ResourceResolver.LSInputImpl(publicId, systemId, baseURI, resourceAsStream);
      }

      private static class LSInputImpl implements LSInput {
         private String publicId;
         private String systemId;
         private String baseUri;
         private InputStream inputStream;

         public LSInputImpl(String publicId, String sysId, String baseURI, InputStream input) {
            this.publicId = publicId;
            this.systemId = sysId;
            this.baseUri = baseURI;
            this.inputStream = input;
         }

         public String getPublicId() {
            return this.publicId;
         }

         public void setPublicId(String publicId) {
         }

         public String getBaseURI() {
            return this.baseUri;
         }

         public InputStream getByteStream() {
            return this.inputStream;
         }

         public boolean getCertifiedText() {
            return false;
         }

         public Reader getCharacterStream() {
            return null;
         }

         public String getEncoding() {
            return null;
         }

         public String getStringData() {
            return null;
         }

         public void setBaseURI(String baseURI) {
         }

         public void setByteStream(InputStream byteStream) {
         }

         public void setCertifiedText(boolean certifiedText) {
         }

         public void setCharacterStream(Reader characterStream) {
         }

         public void setEncoding(String encoding) {
         }

         public void setStringData(String stringData) {
         }

         public String getSystemId() {
            return this.systemId;
         }

         public void setSystemId(String systemId) {
         }
      }
   }

   private static class ClassResourceProvider implements Util.IResourceProvider {
      private final Class<?> _class;
      private ZipFile _zipFile;
      private final String _resourcePath;
      private List<InputStream> _streams;
      private static final String FILE_SCHEME = "file";
      private static final String FILE_SCHEME_PREFIX = "file:";

      public ClassResourceProvider(Class<?> theClass, String mainResourceName) throws IOException {
         this._class = theClass;
         this._resourcePath = this._class.getPackage().getName().replace('.', '/') + "/";
         this._streams = new ArrayList(10);
         URL url = this._class.getResource(mainResourceName);
         if (url == null) {
            Util.getLog().error((String)"Unable to find resource [{}].", (Object)mainResourceName);
            throw new IllegalArgumentException("unable to locate resource " + mainResourceName);
         } else {
            if ("jar".equalsIgnoreCase(url.getProtocol()) && url.getPath() != null && url.getPath().toLowerCase(Locale.ENGLISH).startsWith("file:")) {
               String filePath = url.getPath().substring("file:".length());
               int index = filePath.lastIndexOf(33);
               if (index > -1) {
                  filePath = filePath.substring(0, index);
               }

               if (filePath.isEmpty()) {
                  throw new IllegalArgumentException("unable to locate resource due to filePath being empty");
               }

               Util.getLog().info((String)"Reading resources from zip file path=[{}] ", (Object)filePath);
               filePath = decode(filePath, "UTF-8");
               Util.getLog().info((String)"Reading resources from decoded zip file path=[{}] ", (Object)filePath);
               File file = new File(filePath);
               this._zipFile = new ZipFile(file, 1);
            } else {
               this._zipFile = null;
            }

         }
      }

      private static String decode(String s, String enc) throws UnsupportedEncodingException {
         boolean needToChange = false;
         int numChars = s.length();
         StringBuffer sb = new StringBuffer(numChars > 500 ? numChars / 2 : numChars);
         int i = 0;
         if (enc.length() == 0) {
            throw new UnsupportedEncodingException("Decode: empty string enc parameter");
         } else {
            byte[] bytes = null;

            while(true) {
               while(i < numChars) {
                  char c = s.charAt(i);
                  if (c == '%') {
                     try {
                        if (bytes == null) {
                           bytes = new byte[(numChars - i) / 3];
                        }

                        int pos = 0;

                        while(i + 2 < numChars && c == '%') {
                           int v = Integer.parseInt(s.substring(i + 1, i + 3), 16);
                           if (v < 0) {
                              throw new IllegalArgumentException("Decode: Illegal hex characters in escape (%) pattern - negative value");
                           }

                           bytes[pos++] = (byte)v;
                           i += 3;
                           if (i < numChars) {
                              c = s.charAt(i);
                           }
                        }

                        if (i < numChars && c == '%') {
                           throw new IllegalArgumentException("Decode: Incomplete trailing escape (%) pattern");
                        }

                        sb.append(new String(bytes, 0, pos, enc));
                     } catch (NumberFormatException var10) {
                        throw new IllegalArgumentException("Decode: Illegal hex characters in escape (%) pattern - " + var10.getMessage());
                     }

                     needToChange = true;
                  } else {
                     sb.append(c);
                     ++i;
                  }
               }

               return needToChange ? sb.toString() : s;
            }
         }
      }

      public InputStream getResource(String resourceName) {
         InputStream is = null;
         if (this._zipFile != null) {
            ZipEntry entry = this._zipFile.getEntry(this._resourcePath + resourceName);
            if (entry == null) {
               Util.getLog().error((String)"Unable to read resource [{}{}]", (Object)this._resourcePath, (Object)resourceName);
            } else {
               try {
                  is = this._zipFile.getInputStream(entry);
               } catch (IOException var5) {
                  Util.getLog().error((String)"Unable to read resource [{}]", (Object)(this._resourcePath + resourceName), (Object)var5);
                  is = null;
               }
            }
         } else {
            is = this._class.getResourceAsStream(resourceName);
         }

         if (is != null) {
            this._streams.add(is);
         }

         return is;
      }

      public void close() throws IOException {
         if (this._streams != null) {
            Iterator i$ = this._streams.iterator();

            while(i$.hasNext()) {
               InputStream is = (InputStream)i$.next();

               try {
                  is.close();
               } catch (IOException var5) {
                  Util.getLog().error((String)"Closing resource stream thrown exception. Ignoring.", (Throwable)var5);
               }
            }

            this._streams = null;
         }

         if (this._zipFile != null) {
            try {
               this._zipFile.close();
            } catch (IOException var4) {
               Util.getLog().error((String)"Closing zip file thrown exception. Ignoring.", (Throwable)var4);
            }

            this._zipFile = null;
         }

      }
   }

   private static class ClassLoaderResourceProvider implements Util.IResourceProvider {
      private final String _resourceLocation;
      private final ClassLoader _classLoader;
      private List<InputStream> _streams;

      public ClassLoaderResourceProvider(ClassLoader theClassLoader, String resourceLocation) {
         this._classLoader = theClassLoader;
         this._streams = new ArrayList(10);
         this._resourceLocation = resourceLocation != null && !resourceLocation.isEmpty() ? (resourceLocation.endsWith("/") ? resourceLocation : resourceLocation + "/") : "";
      }

      public InputStream getResource(String resourceName) {
         InputStream is = this._classLoader.getResourceAsStream(this._resourceLocation + resourceName);
         if (is != null) {
            this._streams.add(is);
         }

         return is;
      }

      public void close() throws IOException {
         if (this._streams != null) {
            Iterator i$ = this._streams.iterator();

            while(i$.hasNext()) {
               InputStream is = (InputStream)i$.next();

               try {
                  is.close();
               } catch (IOException var4) {
                  Util.getLog().error((String)"Closing resource stream had thrown exception. Ignoring.", (Throwable)var4);
               }
            }

            this._streams = null;
         }

      }
   }

   private interface IResourceProvider extends Closeable {
      InputStream getResource(String var1);
   }
}
