package com.vmware.vapi.internal.protocol.client.rpc;

import java.io.Closeable;

public interface RestTransport extends Closeable {
   void execute(HttpRequest var1, HttpRequest.HttpResponseHandler var2);
}
