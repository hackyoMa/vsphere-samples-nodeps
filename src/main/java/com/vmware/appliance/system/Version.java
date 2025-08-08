package com.vmware.appliance.system;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Version extends Service, VersionTypes {
   VersionTypes.VersionStruct get();

   VersionTypes.VersionStruct get(InvocationConfig var1);

   void get(AsyncCallback<VersionTypes.VersionStruct> var1);

   void get(AsyncCallback<VersionTypes.VersionStruct> var1, InvocationConfig var2);
}
