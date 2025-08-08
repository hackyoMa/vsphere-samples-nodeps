package com.vmware.vapi.internal.protocol.server.rpc;

import com.vmware.vapi.internal.util.io.IoUtil;
import com.vmware.vapi.protocol.server.rpc.RequestReceiver;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.lang.Validate;

public final class OutputStreamTransportContext implements RequestReceiver.TransportContext {
   private final OutputStream out;

   public OutputStreamTransportContext(OutputStream out) {
      Validate.notNull(out);
      this.out = out;
   }

   public void send(InputStream response, int responseLength, boolean isFinal) throws IOException {
      Validate.notNull(response);
      if (isFinal) {
         IoUtil.copy(response, this.out);
         this.out.flush();
         this.out.close();
      }

   }

   public RequestReceiver.RequestContext getRequestContext() {
      return new RequestReceiver.RequestContext() {
         public String getUserAgent() {
            return null;
         }
      };
   }
}
