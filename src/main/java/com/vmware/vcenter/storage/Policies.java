package com.vmware.vcenter.storage;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;
import java.util.Set;

public interface Policies extends Service, PoliciesTypes {
   List<PoliciesTypes.Summary> list(PoliciesTypes.FilterSpec var1);

   List<PoliciesTypes.Summary> list(PoliciesTypes.FilterSpec var1, InvocationConfig var2);

   void list(PoliciesTypes.FilterSpec var1, AsyncCallback<List<PoliciesTypes.Summary>> var2);

   void list(PoliciesTypes.FilterSpec var1, AsyncCallback<List<PoliciesTypes.Summary>> var2, InvocationConfig var3);

   PoliciesTypes.CompatibilityInfo checkCompatibility(String var1, Set<String> var2);

   PoliciesTypes.CompatibilityInfo checkCompatibility(String var1, Set<String> var2, InvocationConfig var3);

   void checkCompatibility(String var1, Set<String> var2, AsyncCallback<PoliciesTypes.CompatibilityInfo> var3);

   void checkCompatibility(String var1, Set<String> var2, AsyncCallback<PoliciesTypes.CompatibilityInfo> var3, InvocationConfig var4);
}
