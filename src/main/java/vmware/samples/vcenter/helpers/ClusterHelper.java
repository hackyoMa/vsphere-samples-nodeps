package vmware.samples.vcenter.helpers;

import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.bindings.StubFactory;
import com.vmware.vcenter.Cluster;
import com.vmware.vcenter.ClusterTypes;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class ClusterHelper {
   public static String getCluster(StubFactory stubFactory, StubConfiguration sessionStubConfig, String datacenterName, String clusterName) {
      Cluster clusterService = (Cluster)stubFactory.createStub(Cluster.class, sessionStubConfig);
      Set<String> clusters = Collections.singleton(clusterName);
      ClusterTypes.FilterSpec.Builder clusterFilterBuilder = (new ClusterTypes.FilterSpec.Builder()).setNames(clusters);
      if (null != datacenterName) {
         Set<String> datacenters = Collections.singleton(DatacenterHelper.getDatacenter(stubFactory, sessionStubConfig, datacenterName));
         clusterFilterBuilder.setDatacenters(datacenters);
      }

      List<ClusterTypes.Summary> clusterSummaries = clusterService.list(clusterFilterBuilder.build());

      assert clusterSummaries.size() > 0 : "Cluster " + clusterName + "not found in datacenter: " + datacenterName;

      return ((ClusterTypes.Summary)clusterSummaries.get(0)).getCluster();
   }

   public static String getCluster(StubFactory stubFactory, StubConfiguration sessionStubConfig, String clusterName) {
      return getCluster(stubFactory, sessionStubConfig, (String)null, clusterName);
   }
}
