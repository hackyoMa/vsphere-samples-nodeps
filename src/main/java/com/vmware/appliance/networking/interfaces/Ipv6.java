package com.vmware.appliance.networking.interfaces;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Ipv6 extends Service, Ipv6Types {
   void set(String var1, Ipv6Types.Config var2);

   void set(String var1, Ipv6Types.Config var2, InvocationConfig var3);

   void set(String var1, Ipv6Types.Config var2, AsyncCallback<Void> var3);

   void set(String var1, Ipv6Types.Config var2, AsyncCallback<Void> var3, InvocationConfig var4);

   Ipv6Types.Info get(String var1);

   Ipv6Types.Info get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<Ipv6Types.Info> var2);

   void get(String var1, AsyncCallback<Ipv6Types.Info> var2, InvocationConfig var3);
}
