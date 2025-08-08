package com.vmware.vcenter.vm.storage.policy;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Compliance extends Service, ComplianceTypes {
   ComplianceTypes.Info get(String var1);

   ComplianceTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<ComplianceTypes.Info> var2);

   void get(String var1, AsyncCallback<ComplianceTypes.Info> var2, InvocationConfig var3);

   ComplianceTypes.Info check(String var1, ComplianceTypes.CheckSpec var2);

   ComplianceTypes.Info check(String var1, ComplianceTypes.CheckSpec var2, InvocationConfig var3);

   void check(String var1, ComplianceTypes.CheckSpec var2, AsyncCallback<ComplianceTypes.Info> var3);

   void check(String var1, ComplianceTypes.CheckSpec var2, AsyncCallback<ComplianceTypes.Info> var3, InvocationConfig var4);
}
