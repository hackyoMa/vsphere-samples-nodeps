package com.vmware.vcenter.deployment.install.initial_config.remote_psc;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Thumbprint extends Service, ThumbprintTypes {
   String get(ThumbprintTypes.RemoteSpec var1);

   String get(ThumbprintTypes.RemoteSpec var1, InvocationConfig var2);

   void get(ThumbprintTypes.RemoteSpec var1, AsyncCallback<String> var2);

   void get(ThumbprintTypes.RemoteSpec var1, AsyncCallback<String> var2, InvocationConfig var3);
}
