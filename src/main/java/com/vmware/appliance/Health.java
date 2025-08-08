package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Health extends Service, HealthTypes {
   List<Notification> messages(String var1);

   List<Notification> messages(String var1, InvocationConfig var2);

   void messages(String var1, AsyncCallback<List<Notification>> var2);

   void messages(String var1, AsyncCallback<List<Notification>> var2, InvocationConfig var3);
}
