package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Timesync extends Service, TimesyncTypes {
   void set(TimesyncTypes.TimeSyncMode var1);

   void set(TimesyncTypes.TimeSyncMode var1, InvocationConfig var2);

   void set(TimesyncTypes.TimeSyncMode var1, AsyncCallback<Void> var2);

   void set(TimesyncTypes.TimeSyncMode var1, AsyncCallback<Void> var2, InvocationConfig var3);

   TimesyncTypes.TimeSyncMode get();

   TimesyncTypes.TimeSyncMode get(InvocationConfig var1);

   void get(AsyncCallback<TimesyncTypes.TimeSyncMode> var1);

   void get(AsyncCallback<TimesyncTypes.TimeSyncMode> var1, InvocationConfig var2);
}
