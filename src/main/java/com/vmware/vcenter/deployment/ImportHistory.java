package com.vmware.vcenter.deployment;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface ImportHistory extends Service, ImportHistoryTypes {
   ImportHistoryTypes.Info get();

   ImportHistoryTypes.Info get(InvocationConfig var1);

   void get(AsyncCallback<ImportHistoryTypes.Info> var1);

   void get(AsyncCallback<ImportHistoryTypes.Info> var1, InvocationConfig var2);

   void start(ImportHistoryTypes.CreateSpec var1);

   void start(ImportHistoryTypes.CreateSpec var1, InvocationConfig var2);

   void start(ImportHistoryTypes.CreateSpec var1, AsyncCallback<Void> var2);

   void start(ImportHistoryTypes.CreateSpec var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void pause();

   void pause(InvocationConfig var1);

   void pause(AsyncCallback<Void> var1);

   void pause(AsyncCallback<Void> var1, InvocationConfig var2);

   void resume();

   void resume(InvocationConfig var1);

   void resume(AsyncCallback<Void> var1);

   void resume(AsyncCallback<Void> var1, InvocationConfig var2);

   void cancel();

   void cancel(InvocationConfig var1);

   void cancel(AsyncCallback<Void> var1);

   void cancel(AsyncCallback<Void> var1, InvocationConfig var2);
}
