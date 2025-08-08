package vmware.samples.vcenter.helpers;

import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.bindings.StubFactory;
import com.vmware.vcenter.VM;
import com.vmware.vcenter.VMTypes;
import java.util.Collections;
import java.util.List;

public class VmHelper {
   public static String getVM(StubFactory stubFactory, StubConfiguration sessionStubConfig, String vmName) {
      VM vmService = (VM)stubFactory.createStub(VM.class, sessionStubConfig);
      VMTypes.FilterSpec vmFilterSpec = (new VMTypes.FilterSpec.Builder()).setNames(Collections.singleton(vmName)).build();
      List<VMTypes.Summary> vmList = vmService.list(vmFilterSpec);

      assert vmList.size() > 0 && ((VMTypes.Summary)vmList.get(0)).getName().equals(vmName) : "VM with name " + vmName + " not found";

      return ((VMTypes.Summary)vmList.get(0)).getVm();
   }
}
