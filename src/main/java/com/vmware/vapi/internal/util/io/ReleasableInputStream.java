package com.vmware.vapi.internal.util.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ReleasableInputStream extends FilterInputStream {
   public ReleasableInputStream(InputStream in) {
      super(in);
   }

   public boolean markSupported() {
      return false;
   }

   public void mark(int readAheadLimit) {
   }

   public void reset() throws IOException {
      throw new IOException("mark/reset not supported");
   }

   public synchronized void close() throws IOException {
      super.close();
      this.in = new ReleasableInputStream.ExhaustedInputStream();
   }

   private static final class ExhaustedInputStream extends InputStream {
      private ExhaustedInputStream() {
      }

      public int read() {
         return -1;
      }

      // $FF: synthetic method
      ExhaustedInputStream(Object x0) {
         this();
      }
   }
}
