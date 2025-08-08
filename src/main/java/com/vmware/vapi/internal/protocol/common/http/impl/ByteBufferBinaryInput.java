package com.vmware.vapi.internal.protocol.common.http.impl;

import com.vmware.vapi.internal.protocol.common.http.BinaryInput;
import java.nio.ByteBuffer;
import org.apache.commons.lang.Validate;

public final class ByteBufferBinaryInput implements BinaryInput {
   private final ByteBuffer buffer;

   public ByteBufferBinaryInput(ByteBuffer buffer) {
      Validate.notNull(buffer);
      this.buffer = buffer;
   }

   public int read() {
      return this.buffer.remaining() > 0 ? this.buffer.get() : -2;
   }

   public int read(byte[] b, int off, int len) {
      int remaining = this.buffer.remaining();
      if (remaining > 0) {
         int effectiveLen = Math.min(len, remaining);
         this.buffer.get(b, off, effectiveLen);
         return effectiveLen;
      } else {
         return -2;
      }
   }
}
