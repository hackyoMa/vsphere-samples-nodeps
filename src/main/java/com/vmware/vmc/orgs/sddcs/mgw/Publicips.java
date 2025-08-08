package com.vmware.vmc.orgs.sddcs.mgw;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.SddcPublicIp;
import java.util.List;

public interface Publicips extends Service, PublicipsTypes {
   SddcPublicIp get(String var1, String var2, String var3);

   SddcPublicIp get(String var1, String var2, String var3, InvocationConfig var4);

   void get(String var1, String var2, String var3, AsyncCallback<SddcPublicIp> var4);

   void get(String var1, String var2, String var3, AsyncCallback<SddcPublicIp> var4, InvocationConfig var5);

   List<SddcPublicIp> list(String var1, String var2);

   List<SddcPublicIp> list(String var1, String var2, InvocationConfig var3);

   void list(String var1, String var2, AsyncCallback<List<SddcPublicIp>> var3);

   void list(String var1, String var2, AsyncCallback<List<SddcPublicIp>> var3, InvocationConfig var4);
}
