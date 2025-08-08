package com.vmware.vapi.internal.protocol.common.http.impl;

import com.vmware.vapi.internal.protocol.common.http.BinaryInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.lang.Validate;

public final class InputStreamBinaryInput implements BinaryInput {
   private final DataInputStream inp;

   public InputStreamBinaryInput(InputStream inp) {
      Validate.notNull(inp);
      this.inp = new DataInputStream(inp);
   }

   public int read() throws IOException {
      return this.inp.read();
   }

   public int read(byte[] b, int off, int len) throws IOException {
      return this.inp.read(b, off, len);
   }
}
