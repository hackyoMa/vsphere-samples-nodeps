package com.vmware.vcenter;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Folder extends Service, FolderTypes {
   List<FolderTypes.Summary> list(FolderTypes.FilterSpec var1);

   List<FolderTypes.Summary> list(FolderTypes.FilterSpec var1, InvocationConfig var2);

   void list(FolderTypes.FilterSpec var1, AsyncCallback<List<FolderTypes.Summary>> var2);

   void list(FolderTypes.FilterSpec var1, AsyncCallback<List<FolderTypes.Summary>> var2, InvocationConfig var3);
}
