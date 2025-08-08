package vmware.samples.vcenter.helpers;

import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.bindings.StubFactory;
import com.vmware.vcenter.VMTypes;

public class PlacementHelper {
   public static VMTypes.PlacementSpec getPlacementSpecForCluster(StubFactory stubFactory, StubConfiguration sessionStubConfig, String datacenterName, String clusterName, String vmFolderName, String datastoreName) {
      String clusterId = ClusterHelper.getCluster(stubFactory, sessionStubConfig, datacenterName, clusterName);
      System.out.println("Selecting cluster " + clusterName + "(id=" + clusterId + ")");
      String vmFolderId = FolderHelper.getFolder(stubFactory, sessionStubConfig, datacenterName, vmFolderName);
      System.out.println("Selecting folder " + vmFolderName + "id=(" + vmFolderId + ")");
      String datastoreId = DatastoreHelper.getDatastore(stubFactory, sessionStubConfig, datacenterName, datastoreName);
      System.out.println("Selecting datastore " + datastoreName + "(id=" + datastoreId + ")");
      VMTypes.PlacementSpec vmPlacementSpec = new VMTypes.PlacementSpec();
      vmPlacementSpec.setDatastore(datastoreId);
      vmPlacementSpec.setCluster(clusterId);
      vmPlacementSpec.setFolder(vmFolderId);
      return vmPlacementSpec;
   }
}
