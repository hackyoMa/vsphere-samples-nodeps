package com.vmware.vapi.internal.protocol.common.http.impl;

import com.vmware.vapi.internal.protocol.common.http.BinaryInput;
import com.vmware.vapi.internal.protocol.common.http.FrameDeserializer;
import java.io.IOException;

public final class ChunkedTransferEncodingFrameDeserializer implements FrameDeserializer {
   private static final int MAX_HEX_DIGITS_IN_LEN_FIELD = 8;
   private ChunkedTransferEncodingFrameDeserializer.State state;
   private LengthFieldDeserializer lengthDeserializer;
   private int length;
   private FixedLengthFieldDeserializer fixedLengthFieldDeserializer;
   private byte[] payload;

   public ChunkedTransferEncodingFrameDeserializer() {
      this.state = ChunkedTransferEncodingFrameDeserializer.State.LENGTH;
   }

   public byte[] readFrame(BinaryInput inp) throws IOException {
      byte[] result = null;
      boolean enoughData = true;

      while(enoughData && result == null) {
         switch(this.state) {
         case LENGTH:
            enoughData = this.atLength(inp);
            break;
         case DATA:
            enoughData = this.atData(inp);
            break;
         case CR:
            enoughData = this.atCr(inp);
            break;
         case LF:
            enoughData = this.atLf(inp);
            break;
         case FRAME:
            result = this.payload;
         }
      }

      if (result != null) {
         this.state = ChunkedTransferEncodingFrameDeserializer.State.LENGTH;
         this.length = -1;
         this.payload = null;
      }

      return result;
   }

   private boolean atLength(BinaryInput inp) throws IOException {
      if (this.lengthDeserializer == null) {
         this.lengthDeserializer = new LengthFieldDeserializer(8);
      }

      Integer len = this.lengthDeserializer.read(inp);
      if (len == null) {
         return false;
      } else {
         this.lengthDeserializer = null;
         this.length = len;
         this.state = ChunkedTransferEncodingFrameDeserializer.State.DATA;
         return true;
      }
   }

   private boolean atData(BinaryInput inp) throws IOException {
      if (this.fixedLengthFieldDeserializer == null) {
         this.fixedLengthFieldDeserializer = new FixedLengthFieldDeserializer(this.length);
      }

      byte[] frame = this.fixedLengthFieldDeserializer.read(inp);
      if (frame == null) {
         return false;
      } else {
         this.fixedLengthFieldDeserializer = null;
         this.payload = frame;
         this.state = ChunkedTransferEncodingFrameDeserializer.State.CR;
         return true;
      }
   }

   private boolean atCr(BinaryInput inp) throws IOException {
      int b = inp.read();
      if (b == -2) {
         return false;
      } else if (b == -1) {
         throw new IOException("Unexpected end of stream while reading frame trailer.");
      } else if (b != 13) {
         throw new IOException("Expected carriage-return ASCII character. Found " + b);
      } else {
         this.state = ChunkedTransferEncodingFrameDeserializer.State.LF;
         return true;
      }
   }

   private boolean atLf(BinaryInput inp) throws IOException {
      int b = inp.read();
      if (b == -2) {
         return false;
      } else if (b == -1) {
         throw new IOException("Unexpected end of stream while reading frame trailer.");
      } else if (b != 10) {
         throw new IOException("Expected line-feed ASCII character. Found " + b);
      } else {
         this.state = ChunkedTransferEncodingFrameDeserializer.State.FRAME;
         return true;
      }
   }

   private static enum State {
      LENGTH,
      DATA,
      CR,
      LF,
      FRAME;
   }
}
