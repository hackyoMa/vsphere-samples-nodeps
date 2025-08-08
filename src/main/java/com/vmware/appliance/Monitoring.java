package com.vmware.appliance;

import com.vmware.vapi.bindings.Service;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import java.util.List;

public interface Monitoring extends Service, MonitoringTypes {
   List<MonitoringTypes.MonitoredItemData> query(MonitoringTypes.MonitoredItemDataRequest var1);

   List<MonitoringTypes.MonitoredItemData> query(MonitoringTypes.MonitoredItemDataRequest var1, InvocationConfig var2);

   void query(MonitoringTypes.MonitoredItemDataRequest var1, AsyncCallback<List<MonitoringTypes.MonitoredItemData>> var2);

   void query(MonitoringTypes.MonitoredItemDataRequest var1, AsyncCallback<List<MonitoringTypes.MonitoredItemData>> var2, InvocationConfig var3);

   List<MonitoringTypes.MonitoredItem> list();

   List<MonitoringTypes.MonitoredItem> list(InvocationConfig var1);

   void list(AsyncCallback<List<MonitoringTypes.MonitoredItem>> var1);

   void list(AsyncCallback<List<MonitoringTypes.MonitoredItem>> var1, InvocationConfig var2);

   MonitoringTypes.MonitoredItem get(String var1);

   MonitoringTypes.MonitoredItem get(String var1, InvocationConfig var2);

   void get(String var1, AsyncCallback<MonitoringTypes.MonitoredItem> var2);

   void get(String var1, AsyncCallback<MonitoringTypes.MonitoredItem> var2, InvocationConfig var3);
}
