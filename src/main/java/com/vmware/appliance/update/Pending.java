package com.vmware.appliance.update;

import com.vmware.appliance.Notifications;
import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;
import java.util.Map;

public interface Pending extends Service, PendingTypes {
   List<Summary> list(PendingTypes.SourceType var1, String var2);

   List<Summary> list(PendingTypes.SourceType var1, String var2, InvocationConfig var3);

   void list(PendingTypes.SourceType var1, String var2, AsyncCallback<List<Summary>> var3);

   void list(PendingTypes.SourceType var1, String var2, AsyncCallback<List<Summary>> var3, InvocationConfig var4);

   PendingTypes.Info get(String var1);

   PendingTypes.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<PendingTypes.Info> var2);

   void get(String var1, AsyncCallback<PendingTypes.Info> var2, InvocationConfig var3);

   PendingTypes.PrecheckResult precheck(String var1);

   PendingTypes.PrecheckResult precheck(String var1, InvocationConfig var2);

   void precheck(String var1, AsyncCallback<PendingTypes.PrecheckResult> var2);

   void precheck(String var1, AsyncCallback<PendingTypes.PrecheckResult> var2, InvocationConfig var3);

   void stage(String var1);

   void stage(String var1, InvocationConfig var2);

   void stage(String var1, AsyncCallback<Void> var2);

   void stage(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   Notifications validate(String var1, Map<String, String> var2);

   Notifications validate(String var1, Map<String, String> var2, InvocationConfig var3);

   void validate(String var1, Map<String, String> var2, AsyncCallback<Notifications> var3);

   void validate(String var1, Map<String, String> var2, AsyncCallback<Notifications> var3, InvocationConfig var4);

   void install(String var1, Map<String, String> var2);

   void install(String var1, Map<String, String> var2, InvocationConfig var3);

   void install(String var1, Map<String, String> var2, AsyncCallback<Void> var3);

   void install(String var1, Map<String, String> var2, AsyncCallback<Void> var3, InvocationConfig var4);

   void stageAndInstall(String var1, Map<String, String> var2);

   void stageAndInstall(String var1, Map<String, String> var2, InvocationConfig var3);

   void stageAndInstall(String var1, Map<String, String> var2, AsyncCallback<Void> var3);

   void stageAndInstall(String var1, Map<String, String> var2, AsyncCallback<Void> var3, InvocationConfig var4);
}
