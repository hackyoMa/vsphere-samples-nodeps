package com.vmware.appliance.health;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.Calendar;

public interface System extends Service, SystemTypes {
   Calendar lastcheck();

   Calendar lastcheck(InvocationConfig var1);

   void lastcheck(AsyncCallback<Calendar> var1);

   void lastcheck(AsyncCallback<Calendar> var1, InvocationConfig var2);

   SystemTypes.HealthLevel get();

   SystemTypes.HealthLevel get(InvocationConfig var1);

   void get(AsyncCallback<SystemTypes.HealthLevel> var1);

   void get(AsyncCallback<SystemTypes.HealthLevel> var1, InvocationConfig var2);
}
