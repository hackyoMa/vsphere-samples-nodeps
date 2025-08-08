package com.vmware.vapi.vmc.client.authz;

public interface AccessAuthorization {
   char[] getAccessToken();

   int getExpiration();
}
