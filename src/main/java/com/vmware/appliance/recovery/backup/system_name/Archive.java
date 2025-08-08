package com.vmware.appliance.recovery.backup.system_name;

import com.vmware.appliance.recovery.backup.LocationSpec;
import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Archive extends Service, ArchiveTypes {
   ArchiveTypes.Info get(LocationSpec var1, String var2, String var3);

   ArchiveTypes.Info get(LocationSpec var1, String var2, String var3, InvocationConfig var4);

   void get(LocationSpec var1, String var2, String var3, AsyncCallback<ArchiveTypes.Info> var4);

   void get(LocationSpec var1, String var2, String var3, AsyncCallback<ArchiveTypes.Info> var4, InvocationConfig var5);

   List<ArchiveTypes.Summary> list(LocationSpec var1, String var2, ArchiveTypes.FilterSpec var3);

   List<ArchiveTypes.Summary> list(LocationSpec var1, String var2, ArchiveTypes.FilterSpec var3, InvocationConfig var4);

   void list(LocationSpec var1, String var2, ArchiveTypes.FilterSpec var3, AsyncCallback<List<ArchiveTypes.Summary>> var4);

   void list(LocationSpec var1, String var2, ArchiveTypes.FilterSpec var3, AsyncCallback<List<ArchiveTypes.Summary>> var4, InvocationConfig var5);
}
