package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface ImportFlag extends Service, ImportFlagTypes {
   List<ImportFlagTypes.Info> list(String var1);

   List<ImportFlagTypes.Info> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<ImportFlagTypes.Info>> var2);

   void list(String var1, AsyncCallback<List<ImportFlagTypes.Info>> var2, InvocationConfig var3);
}
