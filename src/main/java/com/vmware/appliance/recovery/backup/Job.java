package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Job extends Service, JobTypes {
   JobTypes.ReturnResult cancel(String var1);

   JobTypes.ReturnResult cancel(String var1, InvocationConfig var2);

   void cancel(String var1, AsyncCallback<JobTypes.ReturnResult> var2);

   void cancel(String var1, AsyncCallback<JobTypes.ReturnResult> var2, InvocationConfig var3);

   JobTypes.BackupJobStatus create(JobTypes.BackupRequest var1);

   JobTypes.BackupJobStatus create(JobTypes.BackupRequest var1, InvocationConfig var2);

   void create(JobTypes.BackupRequest var1, AsyncCallback<JobTypes.BackupJobStatus> var2);

   void create(JobTypes.BackupRequest var1, AsyncCallback<JobTypes.BackupJobStatus> var2, InvocationConfig var3);

   List<String> list();

   List<String> list(InvocationConfig var1);

   void list(AsyncCallback<List<String>> var1);

   void list(AsyncCallback<List<String>> var1, InvocationConfig var2);

   JobTypes.BackupJobStatus get(String var1);

   JobTypes.BackupJobStatus get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<JobTypes.BackupJobStatus> var2);

   void get(String var1, AsyncCallback<JobTypes.BackupJobStatus> var2, InvocationConfig var3);
}
