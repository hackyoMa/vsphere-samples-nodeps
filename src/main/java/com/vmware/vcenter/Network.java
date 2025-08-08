package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Network extends Service, NetworkTypes {
   List<NetworkTypes.Summary> list(NetworkTypes.FilterSpec var1);

   List<NetworkTypes.Summary> list(NetworkTypes.FilterSpec var1, InvocationConfig var2);

   void list(NetworkTypes.FilterSpec var1, AsyncCallback<List<NetworkTypes.Summary>> var2);

   void list(NetworkTypes.FilterSpec var1, AsyncCallback<List<NetworkTypes.Summary>> var2, InvocationConfig var3);
}
