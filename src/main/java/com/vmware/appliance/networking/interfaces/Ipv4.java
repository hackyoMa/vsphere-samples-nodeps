package com.vmware.appliance.networking.interfaces;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Ipv4 extends Service, Ipv4Types {
   void set(String var1, Ipv4Types.Config var2);

   void set(String var1, Ipv4Types.Config var2, InvocationConfig var3);

   void set(String var1, Ipv4Types.Config var2, AsyncCallback<Void> var3);

   void set(String var1, Ipv4Types.Config var2, AsyncCallback<Void> var3, InvocationConfig var4);

   Ipv4Types.Info get(String var1);

   Ipv4Types.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<Ipv4Types.Info> var2);

   void get(String var1, AsyncCallback<Ipv4Types.Info> var2, InvocationConfig var3);
}
