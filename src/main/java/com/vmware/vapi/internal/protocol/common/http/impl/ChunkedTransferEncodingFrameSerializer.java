package com.vmware.vapi.internal.protocol.common.http.impl;

import com.vmware.vapi.internal.protocol.common.http.FrameSerializer;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

public class ChunkedTransferEncodingFrameSerializer implements FrameSerializer {
   private static final Charset ASCII = Charset.forName("US-ASCII");
   private static final byte[] CRLF;

   public void writeFrame(OutputStream out, byte[] frame) throws IOException {
      out.write(Integer.toHexString(frame.length).getBytes(ASCII));
      out.write(CRLF);
      out.write(frame);
      out.write(CRLF);
   }

   static {
      CRLF = "\r\n".getBytes(ASCII);
   }
}
