package vmware.samples.vcenter.helpers;

import com.vmware.content.library.StorageBacking;
import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.bindings.StubFactory;
import com.vmware.vcenter.Datastore;
import com.vmware.vcenter.DatastoreTypes;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import vmware.samples.common.authentication.VapiAuthenticationHelper;

public class DatastoreHelper {
   public static String getDatastore(StubFactory stubFactory, StubConfiguration sessionStubConfig, String datacenterName, String datastoreName) {
      Datastore datastoreService = (Datastore)stubFactory.createStub(Datastore.class, sessionStubConfig);
      Set<String> datastores = Collections.singleton(datastoreName);
      List<DatastoreTypes.Summary> datastoreSummaries = null;
      DatastoreTypes.FilterSpec datastoreFilterSpec = null;
      if (null != datacenterName) {
         Set<String> datacenters = Collections.singleton(DatacenterHelper.getDatacenter(stubFactory, sessionStubConfig, datacenterName));
         datastoreFilterSpec = (new DatastoreTypes.FilterSpec.Builder()).setNames(datastores).setDatacenters(datacenters).build();
         datastoreSummaries = datastoreService.list(datastoreFilterSpec);

         assert datastoreSummaries.size() > 0 : "Datastore " + datastoreName + "not found in datacenter : " + datacenterName;
      } else {
         datastoreFilterSpec = (new DatastoreTypes.FilterSpec.Builder()).setNames(datastores).build();
         datastoreSummaries = datastoreService.list(datastoreFilterSpec);

         assert datastoreSummaries.size() > 0 : "Datastore " + datastoreName + " not found";
      }

      return ((DatastoreTypes.Summary)datastoreSummaries.get(datastoreSummaries.size() - 1)).getDatastore();
   }

   public static String getDatastore(StubFactory stubFactory, StubConfiguration sessionStubConfig, String datastoreName) {
      return getDatastore(stubFactory, sessionStubConfig, (String)null, datastoreName);
   }

   public static StorageBacking createStorageBacking(VapiAuthenticationHelper vapiAuthHelper, StubConfiguration sessionStubConfig, String dsName) {
      String dsId = getDatastore(vapiAuthHelper.getStubFactory(), sessionStubConfig, dsName);
      StorageBacking storageBacking = new StorageBacking();
      storageBacking.setType(StorageBacking.Type.DATASTORE);
      storageBacking.setDatastoreId(dsId);
      return storageBacking;
   }
}
