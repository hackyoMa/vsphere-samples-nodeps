package com.vmware.appliance.access;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Shell extends Service, ShellTypes {
   void set(ShellTypes.ShellConfig var1);

   void set(ShellTypes.ShellConfig var1, InvocationConfig var2);

   void set(ShellTypes.ShellConfig var1, AsyncCallback<Void> var2);

   void set(ShellTypes.ShellConfig var1, AsyncCallback<Void> var2, InvocationConfig var3);

   ShellTypes.ShellConfig get();

   ShellTypes.ShellConfig get(InvocationConfig var1);

   void get(AsyncCallback<ShellTypes.ShellConfig> var1);

   void get(AsyncCallback<ShellTypes.ShellConfig> var1, InvocationConfig var2);
}
