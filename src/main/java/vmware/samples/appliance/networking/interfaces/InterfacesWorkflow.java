package vmware.samples.appliance.networking.interfaces;

import com.vmware.appliance.networking.Interfaces;
import com.vmware.appliance.networking.InterfacesTypes;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.appliance.helpers.NetworkingHelper;
import vmware.samples.common.SamplesAbstractBase;

public class InterfacesWorkflow extends SamplesAbstractBase {
   private Interfaces interfacesService;
   private String nic;

   protected void setup() throws Exception {
      this.interfacesService = (Interfaces)this.vapiAuthHelper.getStubFactory().createStub(Interfaces.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      System.out.println("Getting all interfaces info...");
      List<InterfacesTypes.InterfaceInfo> interfaceInfo = this.interfacesService.list();
      Iterator var2 = interfaceInfo.iterator();

      while(var2.hasNext()) {
         InterfacesTypes.InterfaceInfo intInfo = (InterfacesTypes.InterfaceInfo)var2.next();
         System.out.println("Interface name : " + intInfo.getName());
         System.out.println("MAC : " + intInfo.getMac());
         System.out.println("Status : " + intInfo.getStatus());
         System.out.println();
         System.out.println("IPv4 Configuration:");
         System.out.println("-------------------");
         NetworkingHelper.printIPv4Info(intInfo.getIpv4());
         System.out.println();
         System.out.println("IPv6 Configuration:");
         System.out.println("-------------------");
         NetworkingHelper.printIPv6Info(intInfo.getIpv6());
      }

      System.out.println("Getting information for Nic : " + this.nic);
      InterfacesTypes.InterfaceInfo intInfo = this.interfacesService.get(this.nic);
      System.out.println("Interface name : " + intInfo.getName());
      System.out.println("MAC : " + intInfo.getMac());
      System.out.println("Status : " + intInfo.getStatus());
      System.out.println();
      System.out.println("IPv4 Configuration:");
      System.out.println("-------------------");
      NetworkingHelper.printIPv4Info(intInfo.getIpv4());
      System.out.println();
      System.out.println("IPv6 Configuration:");
      System.out.println("-------------------");
      NetworkingHelper.printIPv6Info(intInfo.getIpv6());
   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new InterfacesWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option nicOption = Option.builder().longOpt("nic").desc("OPTIONAL: Specify the interface name.").argName("INTERFACE_NAME").required(false).hasArgs().build();
      List<Option> optionList = Arrays.asList(nicOption);
      super.parseArgs(optionList, args);
      if (this.parsedOptions.get("nic") != null) {
         this.nic = (String)this.parsedOptions.get("nic");
      } else {
         System.out.println("Value for nic option is not specified, hence defaulting to nic0");
         this.nic = "nic0";
      }

   }
}
