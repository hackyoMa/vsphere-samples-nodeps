package com.vmware.vapi.protocol.server.rpc.http.impl;

import com.vmware.vapi.internal.diagnostics.DiagnosticsKey;
import com.vmware.vapi.internal.protocol.common.http.FrameSerializer;
import com.vmware.vapi.internal.protocol.common.http.impl.ChunkedTransferEncodingFrameSerializer;
import com.vmware.vapi.internal.util.io.IoUtil;
import com.vmware.vapi.protocol.server.rpc.RequestReceiver;
import com.vmware.vapi.protocol.server.rpc.http.MediaTypeResolver;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.servlet.AsyncContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpStreamingServlet extends HttpServlet {
   private static final long serialVersionUID = 0L;
   private static final Logger logger = LoggerFactory.getLogger(HttpStreamingServlet.class);
   private static final String NUM_REQUESTS_COUNTER = "numRequestsCounter";
   private final MediaTypeResolver mediaTypeResolver;
   private final long asyncTimeout;

   public HttpStreamingServlet(MediaTypeResolver mediaTypeResolver) {
      this(mediaTypeResolver, -1L);
   }

   public HttpStreamingServlet(MediaTypeResolver mediaTypeResolver, long asyncTimeout) {
      Validate.notNull(mediaTypeResolver);
      this.mediaTypeResolver = mediaTypeResolver;
      this.asyncTimeout = asyncTimeout;
      new DiagnosticsKey(this.getClass().getName(), new String[]{"numRequestsCounter"});
   }

   public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      try {
         this.doPostImpl(request, response);
      } catch (ServletException var4) {
         logger.error((String)"Servlet error while processing POST request", (Throwable)var4);
         throw var4;
      } catch (IOException var5) {
         logger.error((String)"I/O error while processing POST request", (Throwable)var5);
         throw var5;
      } catch (RuntimeException var6) {
         logger.error((String)"Unexpected error while processing POST request", (Throwable)var6);
         throw var6;
      }
   }

   private void doPostImpl(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      this.logRequest(request);
      String contentType = request.getContentType();
      if (contentType == null) {
         throw new ServletException("Missing Content-Type header");
      } else {
         String mediaType = getMediaType(contentType);
         RequestReceiver msgProtocol = this.mediaTypeResolver.getHandler(mediaType);
         if (msgProtocol == null) {
            throw new ServletException("Unexpected Content-Type: " + request.getContentType());
         } else {
            AsyncContext servletAsyncContext = request.startAsync(request, response);
            servletAsyncContext.setTimeout(this.asyncTimeout);
            msgProtocol.requestReceived(request.getInputStream(), createTransport(request, servletAsyncContext));
         }
      }
   }

   static String getMediaType(String contentType) {
      String mediaType = contentType;
      int semicolon = contentType.indexOf(59);
      if (semicolon >= 0) {
         mediaType = contentType.substring(0, semicolon).trim();
      }

      return mediaType;
   }

   private void logRequest(HttpServletRequest request) {
      if (logger.isDebugEnabled()) {
         logger.debug(String.format("Received request from agent '%s' with content-length %s, content-type '%s' and accept header '%s'", request.getHeader("User-Agent"), request.getContentLength(), request.getContentType(), request.getHeader("Accept")));
      }
   }

   private static RequestReceiver.TransportContext createTransport(HttpServletRequest request, AsyncContext servletAsyncContext) {
      RequestReceiver.RequestContext requestContext = buildRequestContext(request);
      String acceptHeader = request.getHeader("Accept");
      if (acceptHeader == null) {
         acceptHeader = "application/json";
      }

      boolean clientAcceptsSingleFrame = acceptHeader.contains("application/json");
      boolean clientAcceptsMultiFrame = acceptHeader.contains("application/vnd.vmware.vapi.framed");
      if (clientAcceptsSingleFrame && clientAcceptsMultiFrame) {
         return new HttpStreamingServlet.AdaptiveTransport(servletAsyncContext, requestContext);
      } else {
         return (RequestReceiver.TransportContext)(clientAcceptsMultiFrame ? new HttpStreamingServlet.MultiFrameTransport(servletAsyncContext, requestContext) : new HttpStreamingServlet.SingleFrameTransport(servletAsyncContext, requestContext));
      }
   }

   private static RequestReceiver.RequestContext buildRequestContext(HttpServletRequest servletRequest) {
      final String userAgent = servletRequest.getHeader("User-Agent");
      return new RequestReceiver.RequestContext() {
         public String getUserAgent() {
            return userAgent;
         }
      };
   }

   private static class AdaptiveTransport extends HttpStreamingServlet.BaseTransport {
      private RequestReceiver.TransportContext decorated;

      public AdaptiveTransport(AsyncContext servletAsyncContext, RequestReceiver.RequestContext requestContext) {
         super(servletAsyncContext, requestContext);
      }

      public synchronized void send(InputStream response, int responseLength, boolean isFinal) throws IOException {
         if (this.decorated == null) {
            if (isFinal) {
               this.decorated = new HttpStreamingServlet.SingleFrameTransport(this.servletAsyncContext, this.getRequestContext());
            } else {
               this.decorated = new HttpStreamingServlet.MultiFrameTransport(this.servletAsyncContext, this.getRequestContext());
            }
         }

         this.decorated.send(response, responseLength, isFinal);
      }
   }

   private static class MultiFrameTransport extends HttpStreamingServlet.BaseTransport {
      private static final FrameSerializer frameSerializer = new ChunkedTransferEncodingFrameSerializer();

      public MultiFrameTransport(AsyncContext servletAsyncContext, RequestReceiver.RequestContext requestContext) {
         super(servletAsyncContext, requestContext);
      }

      public synchronized void send(InputStream response, int responseLength, boolean isFinal) throws IOException {
         this.servletAsyncContext.getResponse().setContentType("application/vnd.vmware.vapi.framed");
         OutputStream out = this.servletAsyncContext.getResponse().getOutputStream();
         byte[] responseFrame = IoUtil.readAll(response);
         frameSerializer.writeFrame(out, responseFrame);
         out.flush();
         if (isFinal) {
            this.servletAsyncContext.complete();
         }

      }
   }

   private static class SingleFrameTransport extends HttpStreamingServlet.BaseTransport {
      public SingleFrameTransport(AsyncContext servletAsyncContext, RequestReceiver.RequestContext requestContext) {
         super(servletAsyncContext, requestContext);
      }

      public synchronized void send(InputStream response, int responseLength, boolean isFinal) throws IOException {
         if (isFinal) {
            this.servletAsyncContext.getResponse().setContentType("application/json");
            OutputStream out = this.servletAsyncContext.getResponse().getOutputStream();
            IoUtil.copy(response, out);
            out.flush();
            this.servletAsyncContext.complete();
         }
      }
   }

   private abstract static class BaseTransport implements RequestReceiver.TransportContext {
      protected final AsyncContext servletAsyncContext;
      protected final RequestReceiver.RequestContext requestContext;

      protected BaseTransport(AsyncContext servletAsyncContext, RequestReceiver.RequestContext requestContext) {
         this.servletAsyncContext = servletAsyncContext;
         this.requestContext = requestContext;
      }

      public RequestReceiver.RequestContext getRequestContext() {
         return this.requestContext;
      }
   }
}
