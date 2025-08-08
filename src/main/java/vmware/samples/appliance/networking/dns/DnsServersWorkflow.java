package vmware.samples.appliance.networking.dns;

import com.vmware.appliance.networking.dns.Servers;
import com.vmware.appliance.networking.dns.ServersTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class DnsServersWorkflow extends SamplesAbstractBase {
   private Servers dnsServerService;
   private ServersTypes.DNSServerMode mode;
   private String[] dnsServers;
   private ServersTypes.DNSServerMode initialDnsServerMode;
   private List<String> initialDnsServers;

   protected void setup() throws Exception {
      this.dnsServerService = (Servers)this.vapiAuthHelper.getStubFactory().createStub(Servers.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      ServersTypes.DNSServerConfig dnsServerConf = this.dnsServerService.get();
      this.initialDnsServerMode = dnsServerConf.getMode();
      if (this.initialDnsServerMode == ServersTypes.DNSServerMode.is_static) {
         this.initialDnsServers = dnsServerConf.getServers();
      }

      System.out.println("DNS Mode : " + this.initialDnsServerMode);
      System.out.println("Existing DNS Servers : " + this.initialDnsServers + "\n");
      ServersTypes.DNSServerConfig dnsServerConf1;
      if (this.mode == ServersTypes.DNSServerMode.is_static) {
         dnsServerConf1 = new ServersTypes.DNSServerConfig();
         dnsServerConf1.setMode(this.mode);
         dnsServerConf1.setServers(Arrays.asList(this.dnsServers));
         this.dnsServerService.set(dnsServerConf1);
         dnsServerConf = this.dnsServerService.get();
         System.out.println("New DNS Mode : " + dnsServerConf.getMode());
         System.out.println("New Modified DNS Servers : " + dnsServerConf.getServers() + "\n");
         dnsServerConf1 = new ServersTypes.DNSServerConfig();
         dnsServerConf1.setMode(ServersTypes.DNSServerMode.is_static);
         dnsServerConf1.setServers(new ArrayList());
         this.dnsServerService.set(dnsServerConf1);
         this.dnsServerService.add(this.dnsServers[0]);
         dnsServerConf = this.dnsServerService.get();
         System.out.println("DNS Mode : " + dnsServerConf.getMode());
         System.out.println("Modified DNS Servers : " + dnsServerConf.getServers() + "\n");
         ServersTypes.TestStatusInfo testInfo = this.dnsServerService.test(Arrays.asList(this.dnsServers));
         ServersTypes.TestStatus status = testInfo.getStatus();
         System.out.println("Test status for the provided DNS servers : " + status);
         Iterator var5 = testInfo.getMessages().iterator();

         while(var5.hasNext()) {
            ServersTypes.Message testMsg = (ServersTypes.Message)var5.next();
            System.out.println("Test Result : " + testMsg.getResult());
            System.out.println("Test Message : " + testMsg.getMessage());
         }
      } else {
         dnsServerConf1 = new ServersTypes.DNSServerConfig();
         dnsServerConf1.setMode(this.mode);
         dnsServerConf1.setServers(new ArrayList());
         this.dnsServerService.set(dnsServerConf1);
         dnsServerConf = this.dnsServerService.get();
         System.out.println("DNS Mode : " + dnsServerConf.getMode());
         System.out.println("DHCP DNS Servers : " + dnsServerConf.getServers() + "\n");
      }

   }

   protected void cleanup() throws Exception {
      System.out.println("\nCleaning up DNS server configurations...");
      if (this.initialDnsServerMode == ServersTypes.DNSServerMode.dhcp) {
         this.initialDnsServers = new ArrayList();
      }

      ServersTypes.DNSServerConfig dnsServerConf = new ServersTypes.DNSServerConfig();
      dnsServerConf.setMode(this.initialDnsServerMode);
      dnsServerConf.setServers(this.initialDnsServers);
      this.dnsServerService.set(dnsServerConf);
   }

   public static void main(String[] args) throws Exception {
      (new DnsServersWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option dnsServerModeOption = Option.builder().longOpt("dnsMode").desc("OPTIONAL: Specify the DNS Mode to be used (DHCP/STATIC).").argName("DNS_MODE").required(true).hasArgs().build();
      Option dnsServersOption = Option.builder().longOpt("dnsServers").desc("OPTIONAL: Specify the DNS server names as comma separated value").argName("DNS_SERVERS").required(true).hasArgs().build();
      List<Option> optionList = Arrays.asList(dnsServerModeOption, dnsServersOption);
      super.parseArgs(optionList, args);
      String serverNames;
      if (this.parsedOptions.get("dnsMode") == null) {
         System.out.println("Value for dnsMode option is not provided, hence defaulting to DHCP");
         this.mode = ServersTypes.DNSServerMode.dhcp;
      } else {
         serverNames = (String)this.parsedOptions.get("dnsMode");
         if (serverNames.equalsIgnoreCase("dhcp")) {
            this.mode = ServersTypes.DNSServerMode.dhcp;
         } else if (serverNames.equalsIgnoreCase("static")) {
            this.mode = ServersTypes.DNSServerMode.is_static;
         } else {
            System.out.println("Unsupported DNS mode : " + serverNames);
            System.exit(0);
         }
      }

      if (this.mode == ServersTypes.DNSServerMode.is_static) {
         if (this.parsedOptions.get("dnsServers") == null) {
            System.out.println("Value for dnsServers option is not provided.");
            System.exit(0);
         }

         serverNames = (String)this.parsedOptions.get("dnsServers");
         this.dnsServers = serverNames.split(",");
      }

   }
}
