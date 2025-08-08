package com.vmware.vapi.internal.protocol.common.http;

import java.io.IOException;
import java.io.OutputStream;

public interface FrameSerializer {
   void writeFrame(OutputStream var1, byte[] var2) throws IOException;
}
