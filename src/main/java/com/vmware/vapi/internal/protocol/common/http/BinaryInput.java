package com.vmware.vapi.internal.protocol.common.http;

import java.io.IOException;

public interface BinaryInput {
   int NO_DATA_TEMPORARY = -2;
   int NO_DATA_PERMANENT = -1;

   int read() throws IOException;

   int read(byte[] var1, int var2, int var3) throws IOException;
}
