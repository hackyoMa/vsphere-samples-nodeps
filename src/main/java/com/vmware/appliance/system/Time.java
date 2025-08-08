package com.vmware.appliance.system;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Time extends Service, TimeTypes {
   TimeTypes.SystemTimeStruct get();

   TimeTypes.SystemTimeStruct get(InvocationConfig var1);

   void get(AsyncCallback<TimeTypes.SystemTimeStruct> var1);

   void get(AsyncCallback<TimeTypes.SystemTimeStruct> var1, InvocationConfig var2);
}
