package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Map;

public interface Schedules extends Service, SchedulesTypes {
   Map<String, SchedulesTypes.Info> list();

   Map<String, SchedulesTypes.Info> list(InvocationConfig var1);

   void list(AsyncCallback<Map<String, SchedulesTypes.Info>> var1);

   void list(AsyncCallback<Map<String, SchedulesTypes.Info>> var1, InvocationConfig var2);

   JobTypes.BackupJobStatus run(String var1, String var2);

   JobTypes.BackupJobStatus run(String var1, String var2, InvocationConfig var3);

   void run(String var1, String var2, AsyncCallback<JobTypes.BackupJobStatus> var3);

   void run(String var1, String var2, AsyncCallback<JobTypes.BackupJobStatus> var3, InvocationConfig var4);

   SchedulesTypes.Info get(String var1);

   SchedulesTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<SchedulesTypes.Info> var2);

   void get(String var1, AsyncCallback<SchedulesTypes.Info> var2, InvocationConfig var3);

   void create(String var1, SchedulesTypes.CreateSpec var2);

   void create(String var1, SchedulesTypes.CreateSpec var2, InvocationConfig var3);

   void create(String var1, SchedulesTypes.CreateSpec var2, AsyncCallback<Void> var3);

   void create(String var1, SchedulesTypes.CreateSpec var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void update(String var1, SchedulesTypes.UpdateSpec var2);

   void update(String var1, SchedulesTypes.UpdateSpec var2, InvocationConfig var3);

   void update(String var1, SchedulesTypes.UpdateSpec var2, AsyncCallback<Void> var3);

   void update(String var1, SchedulesTypes.UpdateSpec var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}
