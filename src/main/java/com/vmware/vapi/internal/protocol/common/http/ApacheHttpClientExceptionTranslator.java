package com.vmware.vapi.internal.protocol.common.http;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.client.exception.ConnectionException;
import com.vmware.vapi.client.exception.SslException;
import com.vmware.vapi.client.exception.TransportProtocolException;
import com.vmware.vapi.internal.common.exception.ExceptionTranslatorBase;
import com.vmware.vapi.internal.core.abort.AbortHandle;
import com.vmware.vapi.internal.core.abort.RequestAbortedException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.CancellationException;
import javax.net.ssl.SSLException;
import org.apache.http.ConnectionClosedException;
import org.apache.http.HttpException;
import org.apache.http.MalformedChunkCodingException;
import org.apache.http.ParseException;

public class ApacheHttpClientExceptionTranslator extends ExceptionTranslatorBase {
   public static RuntimeException translate(Exception e, AbortHandle abortHandle) {
      if (abortHandle != null && abortHandle.isAborted()) {
         return new RequestAbortedException(e.getMessage(), e);
      } else if (e instanceof SSLException) {
         return fixStackTrace(new SslException(e.getMessage(), e));
      } else if (!(e instanceof SocketException) && !(e instanceof SocketTimeoutException) && !(e instanceof ConnectionClosedException) && !(e instanceof InterruptedIOException) && !(e instanceof UnknownHostException)) {
         if (!(e instanceof MalformedChunkCodingException) && !(e instanceof HttpException) && !(e instanceof ParseException) && !(e instanceof CancellationException) && !(e instanceof CoreException) && !(e instanceof IOException)) {
            return e instanceof RuntimeException ? (RuntimeException)e : new RuntimeException(e.getMessage(), e);
         } else {
            return fixStackTrace(new TransportProtocolException(e.getMessage(), e));
         }
      } else {
         return fixStackTrace(new ConnectionException(e.getMessage(), e));
      }
   }
}
