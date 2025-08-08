package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Install extends Service, InstallTypes {
   InstallTypes.InstallSpec get();

   InstallTypes.InstallSpec get(InvocationConfig var1);

   void get(AsyncCallback<InstallTypes.InstallSpec> var1);

   void get(AsyncCallback<InstallTypes.InstallSpec> var1, InvocationConfig var2);

   CheckInfo check(InstallTypes.InstallSpec var1);

   CheckInfo check(InstallTypes.InstallSpec var1, InvocationConfig var2);

   void check(InstallTypes.InstallSpec var1, AsyncCallback<CheckInfo> var2);

   void check(InstallTypes.InstallSpec var1, AsyncCallback<CheckInfo> var2, InvocationConfig var3);

   void start(InstallTypes.InstallSpec var1);

   void start(InstallTypes.InstallSpec var1, InvocationConfig var2);

   void start(InstallTypes.InstallSpec var1, AsyncCallback<Void> var2);

   void start(InstallTypes.InstallSpec var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void cancel();

   void cancel(InvocationConfig var1);

   void cancel(AsyncCallback<Void> var1);

   void cancel(AsyncCallback<Void> var1, InvocationConfig var2);
}
