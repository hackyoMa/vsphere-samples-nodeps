package com.vmware.appliance.networking.dns;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Servers extends Service, ServersTypes {
   ServersTypes.TestStatusInfo test(List<String> var1);

   ServersTypes.TestStatusInfo test(List<String> var1, InvocationConfig var2);

   void test(List<String> var1, AsyncCallback<ServersTypes.TestStatusInfo> var2);

   void test(List<String> var1, AsyncCallback<ServersTypes.TestStatusInfo> var2, InvocationConfig var3);

   void add(String var1);

   void add(String var1, InvocationConfig var2);

   void add(String var1, AsyncCallback<Void> var2);

   void add(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void set(ServersTypes.DNSServerConfig var1);

   void set(ServersTypes.DNSServerConfig var1, InvocationConfig var2);

   void set(ServersTypes.DNSServerConfig var1, AsyncCallback<Void> var2);

   void set(ServersTypes.DNSServerConfig var1, AsyncCallback<Void> var2, InvocationConfig var3);

   ServersTypes.DNSServerConfig get();

   ServersTypes.DNSServerConfig get(InvocationConfig var1);

   void get(AsyncCallback<ServersTypes.DNSServerConfig> var1);

   void get(AsyncCallback<ServersTypes.DNSServerConfig> var1, InvocationConfig var2);
}
