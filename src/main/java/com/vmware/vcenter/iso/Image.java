package com.vmware.vcenter.iso;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;

public interface Image extends Service, ImageTypes {
   String mount(String var1, String var2);

   String mount(String var1, String var2, InvocationConfig var3);

   void mount(String var1, String var2, AsyncCallback<String> var3);

   void mount(String var1, String var2, AsyncCallback<String> var3, InvocationConfig var4);

   void unmount(String var1, String var2);

   void unmount(String var1, String var2, InvocationConfig var3);

   void unmount(String var1, String var2, AsyncCallback<Void> var3);

   void unmount(String var1, String var2, AsyncCallback<Void> var3, InvocationConfig var4);
}
