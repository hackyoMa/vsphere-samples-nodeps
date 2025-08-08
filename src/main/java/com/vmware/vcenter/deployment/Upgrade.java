package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Upgrade extends Service, UpgradeTypes {
   UpgradeTypes.UpgradeSpec get();

   UpgradeTypes.UpgradeSpec get(InvocationConfig var1);

   void get(AsyncCallback<UpgradeTypes.UpgradeSpec> var1);

   void get(AsyncCallback<UpgradeTypes.UpgradeSpec> var1, InvocationConfig var2);

   CheckInfo check(UpgradeTypes.UpgradeSpec var1);

   CheckInfo check(UpgradeTypes.UpgradeSpec var1, InvocationConfig var2);

   void check(UpgradeTypes.UpgradeSpec var1, AsyncCallback<CheckInfo> var2);

   void check(UpgradeTypes.UpgradeSpec var1, AsyncCallback<CheckInfo> var2, InvocationConfig var3);

   void start(UpgradeTypes.UpgradeSpec var1);

   void start(UpgradeTypes.UpgradeSpec var1, InvocationConfig var2);

   void start(UpgradeTypes.UpgradeSpec var1, AsyncCallback<Void> var2);

   void start(UpgradeTypes.UpgradeSpec var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void cancel();

   void cancel(InvocationConfig var1);

   void cancel(AsyncCallback<Void> var1);

   void cancel(AsyncCallback<Void> var1, InvocationConfig var2);
}
