package vmware.samples.vcenter.vm.power;

import com.vmware.vcenter.vm.Power;
import com.vmware.vcenter.vm.PowerTypes;
import java.util.Collections;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;
import vmware.samples.vcenter.helpers.VmHelper;

public class PowerLifeCycle extends SamplesAbstractBase {
   private String vmName;
   private Power vmPowerService;
   private String vmId;

   protected void parseArgs(String[] args) {
      Option vmNameOption = Option.builder().longOpt("vmname").desc("Name of the VM on which the power operations would be performed").required(true).hasArg().argName("VM NAME").build();
      List<Option> optionList = Collections.singletonList(vmNameOption);
      super.parseArgs(optionList, args);
      this.vmName = (String)this.parsedOptions.get("vmname");
   }

   protected void setup() throws Exception {
      this.vmId = VmHelper.getVM(this.vapiAuthHelper.getStubFactory(), this.sessionStubConfig, this.vmName);
      System.out.println("Using VM: " + this.vmName + " (vmId=" + this.vmId + " ) for Power Operations sample.");
      this.vmPowerService = (Power)this.vapiAuthHelper.getStubFactory().createStub(Power.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      System.out.println("# Example: Get current vm power state");
      PowerTypes.Info powerInfo = this.vmPowerService.get(this.vmId);
      if (PowerTypes.State.POWERED_ON.equals(powerInfo.getState())) {
         System.out.println("# Example: VM is powered on, power it off");
         this.vmPowerService.stop(this.vmId);
      }

      System.out.println("# Example: Power on the vm");
      this.vmPowerService.start(this.vmId);
      System.out.println("vm.power->start()");
      System.out.println("# Example: Suspend the vm");
      this.vmPowerService.suspend(this.vmId);
      System.out.println("vm.power->suspend()");
      System.out.println("# Example: Resume the vm");
      this.vmPowerService.start(this.vmId);
      System.out.println("vm.power->resume()");
      System.out.println("# Example: Reset the vm");
      this.vmPowerService.reset(this.vmId);
      System.out.println("vm.power->reset()");
   }

   protected void cleanup() throws Exception {
      System.out.println("# Cleanup: Power off the vm");
      this.vmPowerService.stop(this.vmId);
      System.out.println("vm.power->stop()");
      PowerTypes.Info powerInfo = this.vmPowerService.get(this.vmId);
      if (PowerTypes.State.POWERED_OFF.equals(powerInfo.getState())) {
         System.out.println("VM is powered off");
      } else {
         System.out.println("vm.Power Warning: Could not power off vm");
      }

   }

   public static void main(String[] args) throws Exception {
      (new PowerLifeCycle()).execute(args);
   }
}
