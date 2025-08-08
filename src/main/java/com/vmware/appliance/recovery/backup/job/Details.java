package com.vmware.appliance.recovery.backup.job;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Map;

public interface Details extends Service, DetailsTypes {
   Map<String, DetailsTypes.Info> list(DetailsTypes.FilterSpec var1);

   Map<String, DetailsTypes.Info> list(DetailsTypes.FilterSpec var1, InvocationConfig var2);

   void list(DetailsTypes.FilterSpec var1, AsyncCallback<Map<String, DetailsTypes.Info>> var2);

   void list(DetailsTypes.FilterSpec var1, AsyncCallback<Map<String, DetailsTypes.Info>> var2, InvocationConfig var3);
}
