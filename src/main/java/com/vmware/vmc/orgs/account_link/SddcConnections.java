package com.vmware.vmc.orgs.account_link;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.AwsSddcConnection;
import java.util.List;

public interface SddcConnections extends Service, SddcConnectionsTypes {
   List<AwsSddcConnection> get(String var1, String var2);

   List<AwsSddcConnection> get(String var1, String var2, InvocationConfig var3);

   void get(String var1, String var2, AsyncCallback<List<AwsSddcConnection>> var3);

   void get(String var1, String var2, AsyncCallback<List<AwsSddcConnection>> var3, InvocationConfig var4);
}
