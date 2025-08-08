package com.vmware.vapi.vmc.client.authz;

public interface AuthorizationResponseHandler {
   void onResult(AccessAuthorization var1);

   void onError(Exception var1);
}
