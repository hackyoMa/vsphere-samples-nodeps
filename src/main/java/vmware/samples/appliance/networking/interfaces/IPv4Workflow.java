package vmware.samples.appliance.networking.interfaces;

import com.vmware.appliance.networking.interfaces.Ipv4;
import com.vmware.appliance.networking.interfaces.Ipv4Types;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.appliance.helpers.NetworkingHelper;
import vmware.samples.common.SamplesAbstractBase;

public class IPv4Workflow extends SamplesAbstractBase {
   private Ipv4 ipv4Service;
   private String nic;
   private Ipv4Types.Mode mode;
   private String address;
   private String defaultGateway;
   private long prefix;
   private Ipv4Types.Mode initialMode;
   private String initialAddress;
   private long initialPrefix;
   private String initialDefaultGateway;

   protected void setup() throws Exception {
      this.ipv4Service = (Ipv4)this.vapiAuthHelper.getStubFactory().createStub(Ipv4.class, this.sessionStubConfig);
      Ipv4Types.Info ipv4Info = this.ipv4Service.get(this.nic);
      this.initialMode = ipv4Info.getMode();
      if (this.initialMode == Ipv4Types.Mode.STATIC) {
         this.initialAddress = ipv4Info.getAddress();
         this.initialDefaultGateway = ipv4Info.getDefaultGateway();
         this.initialPrefix = ipv4Info.getPrefix();
      }

   }

   protected void run() throws Exception {
      Ipv4Types.Config cfg = new Ipv4Types.Config();
      cfg.setMode(this.mode);
      if (this.mode.equals(Ipv4Types.Mode.STATIC)) {
         cfg.setAddress(this.address);
         cfg.setDefaultGateway(this.defaultGateway);
         cfg.setPrefix(this.prefix);
      }

      System.out.println("Setting IPv4 address for nic : " + this.nic + " with mode : " + this.mode);
      this.ipv4Service.set(this.nic, cfg);
      System.out.println();
      System.out.println("IPv4 Address information for nic : " + this.nic);
      System.out.println("----------------------------------------");
      Ipv4Types.Info ipv4Info = this.ipv4Service.get(this.nic);
      NetworkingHelper.printIPv4Info(ipv4Info);
   }

   protected void cleanup() throws Exception {
      System.out.println("\nCleaning up IPv4 Configuration...");
      Ipv4Types.Config cfg = new Ipv4Types.Config();
      cfg.setMode(this.initialMode);
      if (this.initialMode == Ipv4Types.Mode.STATIC) {
         cfg.setAddress(this.initialAddress);
         cfg.setPrefix(this.initialPrefix);
         cfg.setDefaultGateway(this.initialDefaultGateway);
      }

      this.ipv4Service.set(this.nic, cfg);
   }

   public static void main(String[] args) throws Exception {
      (new IPv4Workflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option nicOption = Option.builder().longOpt("nic").desc("REQUIRED: Specify the interface name.").argName("INTERFACE_NAME").required(true).hasArgs().build();
      Option modeOption = Option.builder().longOpt("mode").desc("OPTIONAL: Specify the IPv4 mode (DHCP, STATIC, UNCONFIGURED)").argName("IPv4_MODE").required(false).hasArgs().build();
      Option addressOption = Option.builder().longOpt("address").desc("OPTIONAL: Specify the IP address to set if mode is Static").argName("IPv4_ADDRESS").required(false).hasArgs().build();
      Option prefixOption = Option.builder().longOpt("prefix").desc("OPTIONAL: Specify the prefix to set if mode is Static").argName("IPv4_PREFIX").required(false).hasArgs().build();
      Option gatewayOption = Option.builder().longOpt("defaultGateway").desc("OPTIONAL: Specify the Default gateway to set if mode is Static").argName("IPv4_DEFAULT_GATEWAY").required(false).hasArgs().build();
      List<Option> optionList = Arrays.asList(nicOption, modeOption, addressOption, prefixOption, gatewayOption);
      super.parseArgs(optionList, args);
      this.nic = (String)this.parsedOptions.get("nic");
      if (this.parsedOptions.get("mode") != null) {
         String ipMode = (String)this.parsedOptions.get("mode");
         this.mode = Ipv4Types.Mode.valueOf(ipMode.toUpperCase());
      } else {
         System.out.println("Value for option mode is not provided, hence defaulting to DHCP");
         this.mode = Ipv4Types.Mode.DHCP;
      }

      if (this.mode.equals(Ipv4Types.Mode.STATIC)) {
         if (this.parsedOptions.get("address") == null || this.parsedOptions.get("defaultGateway") == null || this.parsedOptions.get("prefix") == null) {
            System.out.println("Please provide values for options server, defaultGateway and prefix when mode is STATIC");
            System.exit(0);
         }

         this.address = (String)this.parsedOptions.get("address");
         this.defaultGateway = (String)this.parsedOptions.get("defaultGateway");
         this.prefix = Long.parseLong((String)this.parsedOptions.get("prefix"));
      }

   }
}
