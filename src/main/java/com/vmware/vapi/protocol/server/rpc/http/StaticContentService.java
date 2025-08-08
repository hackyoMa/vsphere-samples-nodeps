package com.vmware.vapi.protocol.server.rpc.http;

import java.io.IOException;
import org.springframework.core.io.Resource;

public interface StaticContentService extends Service {
   void setContentBase(Resource var1) throws IOException;

   Resource getContentBase();

   String getContentBasePath();

   void setDirListing(boolean var1);

   boolean getDirListing();
}
