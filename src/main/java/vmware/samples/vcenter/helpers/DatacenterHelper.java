package vmware.samples.vcenter.helpers;

import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.bindings.StubFactory;
import com.vmware.vcenter.Datacenter;
import com.vmware.vcenter.DatacenterTypes;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class DatacenterHelper {
   public static String getDatacenter(StubFactory stubFactory, StubConfiguration sessionStubConfig, String datacenterName) {
      Datacenter datacenterService = (Datacenter)stubFactory.createStub(Datacenter.class, sessionStubConfig);
      Set<String> datacenterNames = Collections.singleton(datacenterName);
      DatacenterTypes.FilterSpec dcFilterSpec = (new DatacenterTypes.FilterSpec.Builder()).setNames(datacenterNames).build();
      List<DatacenterTypes.Summary> dcSummaries = datacenterService.list(dcFilterSpec);

      assert dcSummaries.size() > 0 : "Datacenter with name " + datacenterName + " not found.";

      return ((DatacenterTypes.Summary)dcSummaries.get(0)).getDatacenter();
   }
}
