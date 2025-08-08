package com.vmware.appliance.recovery.restore;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Job extends Service, JobTypes {
   JobTypes.ReturnResult cancel();

   JobTypes.ReturnResult cancel(InvocationConfig var1);

   void cancel(AsyncCallback<JobTypes.ReturnResult> var1);

   void cancel(AsyncCallback<JobTypes.ReturnResult> var1, InvocationConfig var2);

   JobTypes.RestoreJobStatus create(JobTypes.RestoreRequest var1);

   JobTypes.RestoreJobStatus create(JobTypes.RestoreRequest var1, InvocationConfig var2);

   void create(JobTypes.RestoreRequest var1, AsyncCallback<JobTypes.RestoreJobStatus> var2);

   void create(JobTypes.RestoreRequest var1, AsyncCallback<JobTypes.RestoreJobStatus> var2, InvocationConfig var3);

   JobTypes.RestoreJobStatus get();

   JobTypes.RestoreJobStatus get(InvocationConfig var1);

   void get(AsyncCallback<JobTypes.RestoreJobStatus> var1);

   void get(AsyncCallback<JobTypes.RestoreJobStatus> var1, InvocationConfig var2);
}
