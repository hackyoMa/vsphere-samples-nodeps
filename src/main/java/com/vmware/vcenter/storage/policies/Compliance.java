package com.vmware.vcenter.storage.policies;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Compliance extends Service, ComplianceTypes {
   List<ComplianceTypes.Summary> list(ComplianceTypes.FilterSpec var1);

   List<ComplianceTypes.Summary> list(ComplianceTypes.FilterSpec var1, InvocationConfig var2);

   void list(ComplianceTypes.FilterSpec var1, AsyncCallback<List<ComplianceTypes.Summary>> var2);

   void list(ComplianceTypes.FilterSpec var1, AsyncCallback<List<ComplianceTypes.Summary>> var2, InvocationConfig var3);
}
