package com.vmware.vcenter.storage.policies.compliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Map;

public interface VM extends Service, VMTypes {
   Map<String, VMTypes.Info> list(VMTypes.FilterSpec var1);

   Map<String, VMTypes.Info> list(VMTypes.FilterSpec var1, InvocationConfig var2);

   void list(VMTypes.FilterSpec var1, AsyncCallback<Map<String, VMTypes.Info>> var2);

   void list(VMTypes.FilterSpec var1, AsyncCallback<Map<String, VMTypes.Info>> var2, InvocationConfig var3);
}
