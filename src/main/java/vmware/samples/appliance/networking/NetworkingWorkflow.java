package vmware.samples.appliance.networking;

import com.vmware.appliance.Networking;
import com.vmware.appliance.NetworkingTypes;
import com.vmware.appliance.networking.InterfacesTypes;
import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;
import org.apache.commons.cli.Option;
import vmware.samples.appliance.helpers.NetworkingHelper;
import vmware.samples.common.SamplesAbstractBase;

public class NetworkingWorkflow extends SamplesAbstractBase {
   private Networking networkingService;
   private boolean enableIPv6;
   private boolean reset;
   private boolean initialIPv6Config = false;

   protected void setup() throws Exception {
      this.networkingService = (Networking)this.vapiAuthHelper.getStubFactory().createStub(Networking.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      NetworkingTypes.Info networkInfo = this.networkingService.get();
      NetworkingHelper.printNetworkInfo(networkInfo);
      System.out.println();
      if (((InterfacesTypes.InterfaceInfo)((Entry)networkInfo.getInterfaces().entrySet().iterator().next()).getValue()).getIpv6() != null) {
         this.initialIPv6Config = true;
      }

      NetworkingTypes.UpdateSpec spec = new NetworkingTypes.UpdateSpec();
      spec.setIpv6Enabled(this.enableIPv6);
      if (this.enableIPv6) {
         System.out.println("Enabling IPv6...");
      } else {
         System.out.println("Disabling IPv6...");
      }

      System.out.println();
      this.networkingService.update(spec);
      networkInfo = this.networkingService.get();
      NetworkingHelper.printNetworkInfo(networkInfo);
      if (this.reset) {
         System.out.println();
         System.out.println("Refreshing network configuration...");
         System.out.println();
         this.networkingService.reset();
         networkInfo = this.networkingService.get();
         NetworkingHelper.printNetworkInfo(networkInfo);
      }

   }

   protected void cleanup() throws Exception {
      System.out.println();
      System.out.println("Cleaning up IPv6 configuration...");
      System.out.println();
      NetworkingTypes.UpdateSpec spec = new NetworkingTypes.UpdateSpec();
      spec.setIpv6Enabled(this.initialIPv6Config);
      this.networkingService.update(spec);
      NetworkingTypes.Info networkInfo = this.networkingService.get();
      NetworkingHelper.printNetworkInfo(networkInfo);
   }

   public static void main(String[] args) throws Exception {
      (new NetworkingWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option ipv6Option = Option.builder().longOpt("enableIPv6").desc("REQUIRED: Specify this option if you want to enable IPv6").argName("IPV6_ENABLE").required(false).type(Boolean.class).build();
      Option resetOption = Option.builder().longOpt("reset").desc("REQUIRED: Specify this option if you want to reset and refresh the network").argName("RESET").required(false).type(Boolean.class).build();
      List<Option> optionList = Arrays.asList(ipv6Option, resetOption);
      super.parseArgs(optionList, args);
      Object enableIPv6Option = this.parsedOptions.get("enableIPv6");
      if (enableIPv6Option != null) {
         this.enableIPv6 = (Boolean)enableIPv6Option;
      } else {
         this.enableIPv6 = false;
      }

      Object resetNetworkOption = this.parsedOptions.get("reset");
      if (resetNetworkOption != null) {
         this.reset = (Boolean)resetNetworkOption;
      } else {
         this.reset = false;
      }

   }
}
