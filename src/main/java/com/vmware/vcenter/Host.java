package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Host extends Service, HostTypes {
   String create(HostTypes.CreateSpec var1);

   String create(HostTypes.CreateSpec var1, InvocationConfig var2);

   void create(HostTypes.CreateSpec var1, AsyncCallback<String> var2);

   void create(HostTypes.CreateSpec var1, AsyncCallback<String> var2, InvocationConfig var3);

   void delete(String var1);

   void delete(String var1, InvocationConfig var2);

   void delete(String var1, AsyncCallback<Void> var2);

   void delete(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   List<HostTypes.Summary> list(HostTypes.FilterSpec var1);

   List<HostTypes.Summary> list(HostTypes.FilterSpec var1, InvocationConfig var2);

   void list(HostTypes.FilterSpec var1, AsyncCallback<List<HostTypes.Summary>> var2);

   void list(HostTypes.FilterSpec var1, AsyncCallback<List<HostTypes.Summary>> var2, InvocationConfig var3);

   void connect(String var1);

   void connect(String var1, InvocationConfig var2);

   void connect(String var1, AsyncCallback<Void> var2);

   void connect(String var1, AsyncCallback<Void> var2, InvocationConfig var3);

   void disconnect(String var1);

   void disconnect(String var1, InvocationConfig var2);

   void disconnect(String var1, AsyncCallback<Void> var2);

   void disconnect(String var1, AsyncCallback<Void> var2, InvocationConfig var3);
}
