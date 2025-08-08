package com.vmware.appliance.logging;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Forwarding extends Service, ForwardingTypes {
   List<ForwardingTypes.ConnectionStatus> test(Boolean var1);

   List<ForwardingTypes.ConnectionStatus> test(Boolean var1, InvocationConfig var2);

   void test(Boolean var1, AsyncCallback<List<ForwardingTypes.ConnectionStatus>> var2);

   void test(Boolean var1, AsyncCallback<List<ForwardingTypes.ConnectionStatus>> var2, InvocationConfig var3);

   void set(List<ForwardingTypes.Config> var1);

   void set(List<ForwardingTypes.Config> var1, InvocationConfig var2);

   void set(List<ForwardingTypes.Config> var1, AsyncCallback<Void> var2);

   void set(List<ForwardingTypes.Config> var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<ForwardingTypes.Config> get();

   List<ForwardingTypes.Config> get(InvocationConfig var1);

   void get(AsyncCallback<List<ForwardingTypes.Config>> var1);

   void get(AsyncCallback<List<ForwardingTypes.Config>> var1, InvocationConfig var2);
}
