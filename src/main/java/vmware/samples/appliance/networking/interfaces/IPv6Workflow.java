package vmware.samples.appliance.networking.interfaces;

import com.vmware.appliance.networking.interfaces.Ipv6;
import com.vmware.appliance.networking.interfaces.Ipv6Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.cli.Option;
import vmware.samples.appliance.helpers.NetworkingHelper;
import vmware.samples.common.SamplesAbstractBase;

public class IPv6Workflow extends SamplesAbstractBase {
   private Ipv6 ipv6Service;
   private String nic;
   private boolean autoconf;
   private boolean dhcp;
   private List<Ipv6Types.Address> addresses = new ArrayList();
   private Map<String, String> addressPrefixMap = new HashMap();
   private String defaultGateway = "";
   private boolean initialDhcp;
   private boolean initialAutoconf;
   private List<Ipv6Types.Address> initialAddresses;
   private String initialDefaultGateway;

   protected void setup() throws Exception {
      this.ipv6Service = (Ipv6)this.vapiAuthHelper.getStubFactory().createStub(Ipv6.class, this.sessionStubConfig);
      Ipv6Types.Info ipv6Info = this.ipv6Service.get(this.nic);
      this.initialDhcp = ipv6Info.getDhcp();
      this.initialAutoconf = ipv6Info.getAutoconf();
      if (!this.initialDhcp) {
         List<Ipv6Types.AddressInfo> addressInfo = ipv6Info.getAddresses();
         Iterator var3 = addressInfo.iterator();

         while(var3.hasNext()) {
            Ipv6Types.AddressInfo adrsInfo = (Ipv6Types.AddressInfo)var3.next();
            Ipv6Types.Address addr = new Ipv6Types.Address();
            addr.setAddress(adrsInfo.getAddress());
            addr.setPrefix(adrsInfo.getPrefix());
            this.initialAddresses.add(addr);
         }

         this.initialDefaultGateway = ipv6Info.getDefaultGateway();
      } else {
         this.initialAddresses = new ArrayList();
         this.initialDefaultGateway = "";
      }

   }

   protected void run() throws Exception {
      Ipv6Types.Config cfg = new Ipv6Types.Config();
      System.out.println("Setting " + this.nic + " IPv6 configuration...");
      cfg.setAutoconf(this.autoconf);
      cfg.setDhcp(this.dhcp);
      Iterator var2 = this.addressPrefixMap.entrySet().iterator();

      while(var2.hasNext()) {
         Entry<String, String> addressEntry = (Entry)var2.next();
         Ipv6Types.Address addr = new Ipv6Types.Address();
         addr.setAddress((String)addressEntry.getKey());
         addr.setPrefix(Long.parseLong((String)addressEntry.getValue()));
         this.addresses.add(addr);
      }

      cfg.setAddresses(this.addresses);
      cfg.setDefaultGateway(this.defaultGateway);
      this.ipv6Service.set(this.nic, cfg);
      System.out.println();
      System.out.println("IPv6 Information for nic : " + this.nic);
      System.out.println("--------------------------------");
      Ipv6Types.Info ipv6Info = this.ipv6Service.get(this.nic);
      NetworkingHelper.printIPv6Info(ipv6Info);
   }

   protected void cleanup() throws Exception {
      System.out.println("\nCleaning up IPv6 Configuration...");
      Ipv6Types.Config cfg = new Ipv6Types.Config();
      cfg.setAutoconf(this.initialAutoconf);
      cfg.setDhcp(this.initialDhcp);
      cfg.setAddresses(this.initialAddresses);
      cfg.setDefaultGateway(this.initialDefaultGateway);
      this.ipv6Service.set(this.nic, cfg);
   }

   public static void main(String[] args) throws Exception {
      (new IPv6Workflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option nicOption = Option.builder().longOpt("nic").desc("REQUIRED: Specify the interface name.").argName("INTERFACE_NAME").required(true).hasArgs().build();
      Option dhcpOption = Option.builder().longOpt("enableDhcp").desc("OPTIONAL: Specify this option to enable DHCP").argName("DHCP").required(false).type(Boolean.class).build();
      Option autoConfOption = Option.builder().longOpt("enableAutoconf").desc("OPTIONAL: Specify this option to enable Autoconf").argName("AUTOCONF").required(false).type(Boolean.class).build();
      Option addressOption = Option.builder().longOpt("addresses").desc("OPTIONAL: Specify the IPv6 address as comma separated value and specify address as address-prefix format ex: <IPv6 address>-<prefix> if dhcp is false").argName("IPv6_ADDRESSES").required(false).hasArgs().build();
      Option gatewayOption = Option.builder().longOpt("defaultGateway").desc("OPTIONAL: Specify the default gateway.").argName("IPv6_DEFAULT_GATEWAY").required(false).hasArgs().build();
      List<Option> optionList = Arrays.asList(nicOption, dhcpOption, addressOption, autoConfOption, gatewayOption);
      super.parseArgs(optionList, args);
      this.nic = (String)this.parsedOptions.get("nic");
      if (this.parsedOptions.get("enableAutoconf") != null) {
         this.autoconf = (Boolean)this.parsedOptions.get("enableAutoconf");
      } else {
         System.out.println("Autoconf option is not specified, hence defaulting to false");
         this.autoconf = false;
      }

      if (this.parsedOptions.get("enableDhcp") != null) {
         this.dhcp = (Boolean)this.parsedOptions.get("enableDhcp");
      } else {
         this.dhcp = false;
      }

      if (!this.dhcp) {
         if (this.parsedOptions.get("addresses") == null || this.parsedOptions.get("defaultGateway") == null) {
            System.out.println("Values for addresses and defaultGateway options has to be provided, if dhcp option is not specified");
            System.exit(0);
         }

         String[] addr = ((String)this.parsedOptions.get("addresses")).split(",");
         String[] var9 = addr;
         int var10 = addr.length;

         for(int var11 = 0; var11 < var10; ++var11) {
            String adrs = var9[var11];
            String[] addressPrefix = adrs.split("-");
            this.addressPrefixMap.put(addressPrefix[0], addressPrefix[1]);
         }

         this.defaultGateway = (String)this.parsedOptions.get("defaultGateway");
      }

   }
}
