package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface SystemName extends Service, SystemNameTypes {
   List<String> list(LocationSpec var1);

   List<String> list(LocationSpec var1, InvocationConfig var2);

   void list(LocationSpec var1, AsyncCallback<List<String>> var2);

   void list(LocationSpec var1, AsyncCallback<List<String>> var2, InvocationConfig var3);
}
