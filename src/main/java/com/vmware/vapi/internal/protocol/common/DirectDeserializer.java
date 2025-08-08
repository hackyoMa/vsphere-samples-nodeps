package com.vmware.vapi.internal.protocol.common;

import java.io.IOException;
import java.io.InputStream;

public interface DirectDeserializer {
   void deserialize(DataValueBuilder var1, InputStream var2) throws IOException;
}
