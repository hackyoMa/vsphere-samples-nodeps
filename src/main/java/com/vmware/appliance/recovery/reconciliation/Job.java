package com.vmware.appliance.recovery.reconciliation;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Job extends Service, JobTypes {
   JobTypes.Info create(JobTypes.CreateSpec var1);

   JobTypes.Info create(JobTypes.CreateSpec var1, InvocationConfig var2);

   void create(JobTypes.CreateSpec var1, AsyncCallback<JobTypes.Info> var2);

   void create(JobTypes.CreateSpec var1, AsyncCallback<JobTypes.Info> var2, InvocationConfig var3);

   JobTypes.Info get();

   JobTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<JobTypes.Info> var1);

   void get(AsyncCallback<JobTypes.Info> var1, InvocationConfig var2);
}
