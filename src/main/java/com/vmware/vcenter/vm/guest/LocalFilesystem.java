package com.vmware.vcenter.vm.guest;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Map;

public interface LocalFilesystem extends Service, LocalFilesystemTypes {
   Map<String, LocalFilesystemTypes.Info> get(String var1);

   Map<String, LocalFilesystemTypes.Info> get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<Map<String, LocalFilesystemTypes.Info>> var2);

   void get(String var1, AsyncCallback<Map<String, LocalFilesystemTypes.Info>> var2, InvocationConfig var3);
}
