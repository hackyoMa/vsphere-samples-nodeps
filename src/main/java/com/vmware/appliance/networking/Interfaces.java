package com.vmware.appliance.networking;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Interfaces extends Service, InterfacesTypes {
   List<InterfacesTypes.InterfaceInfo> list();

   List<InterfacesTypes.InterfaceInfo> list(InvocationConfig var1);

   void list(AsyncCallback<List<InterfacesTypes.InterfaceInfo>> var1);

   void list(AsyncCallback<List<InterfacesTypes.InterfaceInfo>> var1, InvocationConfig var2);

   InterfacesTypes.InterfaceInfo get(String var1);

   InterfacesTypes.InterfaceInfo get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<InterfacesTypes.InterfaceInfo> var2);

   void get(String var1, AsyncCallback<InterfacesTypes.InterfaceInfo> var2, InvocationConfig var3);
}
