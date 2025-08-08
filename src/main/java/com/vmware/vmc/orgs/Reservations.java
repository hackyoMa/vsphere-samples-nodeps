package com.vmware.vmc.orgs;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vmc.model.MaintenanceWindowEntry;
import java.util.List;

public interface Reservations extends Service, ReservationsTypes {
   List<MaintenanceWindowEntry> list(String var1);

   List<MaintenanceWindowEntry> list(String var1, InvocationConfig var2);

   void list(String var1, AsyncCallback<List<MaintenanceWindowEntry>> var2);

   void list(String var1, AsyncCallback<List<MaintenanceWindowEntry>> var2, InvocationConfig var3);
}
