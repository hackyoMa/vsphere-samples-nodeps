package com.vmware.vapi.internal.protocol.common;

import com.vmware.vapi.data.DataValue;
import java.io.IOException;
import java.io.OutputStream;

public interface DirectSerializer {
   void serialize(DataValue var1, OutputStream var2, SerializerConfig var3) throws IOException;
}
