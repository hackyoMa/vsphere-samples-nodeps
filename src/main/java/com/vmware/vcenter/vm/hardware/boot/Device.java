package com.vmware.vcenter.vm.hardware.boot;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Device extends Service, DeviceTypes {
   List<DeviceTypes.Entry> get(String var1);

   List<DeviceTypes.Entry> get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<List<DeviceTypes.Entry>> var2);

   void get(String var1, AsyncCallback<List<DeviceTypes.Entry>> var2, InvocationConfig var3);

   void set(String var1, List<DeviceTypes.Entry> var2);

   void set(String var1, List<DeviceTypes.Entry> var2, InvocationConfig var3);

   void set(String var1, List<DeviceTypes.Entry> var2, AsyncCallback<Void> var3);

   void set(String var1, List<DeviceTypes.Entry> var2, AsyncCallback<Void> var3, InvocationConfig var4);
}
