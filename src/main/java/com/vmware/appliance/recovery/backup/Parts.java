package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Parts extends Service, PartsTypes {
   List<PartsTypes.Part> list();

   List<PartsTypes.Part> list(InvocationConfig var1);

   void list(AsyncCallback<List<PartsTypes.Part>> var1);

   void list(AsyncCallback<List<PartsTypes.Part>> var1, InvocationConfig var2);

   long get(String var1);

   long get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<Long> var2);

   void get(String var1, AsyncCallback<Long> var2, InvocationConfig var3);
}
