package com.vmware.vapi.internal.protocol.common.http;

import java.io.IOException;

public interface FrameDeserializer {
   byte[] readFrame(BinaryInput var1) throws IOException;
}
