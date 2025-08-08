package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface ExportFlag extends Service, ExportFlagTypes {
   List<ExportFlagTypes.Info> list();

   List<ExportFlagTypes.Info> list(InvocationConfig var1);

   void list(AsyncCallback<List<ExportFlagTypes.Info>> var1);

   void list(AsyncCallback<List<ExportFlagTypes.Info>> var1, InvocationConfig var2);
}
