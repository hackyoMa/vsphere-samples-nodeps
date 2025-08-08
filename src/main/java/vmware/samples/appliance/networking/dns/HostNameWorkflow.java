package vmware.samples.appliance.networking.dns;

import com.vmware.appliance.networking.dns.Hostname;
import com.vmware.appliance.networking.dns.HostnameTypes;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class HostNameWorkflow extends SamplesAbstractBase {
   private Hostname dnsHostnameService;
   private String dnsHostname;

   protected void setup() throws Exception {
      this.dnsHostnameService = (Hostname)this.vapiAuthHelper.getStubFactory().createStub(Hostname.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      System.out.println("DNS Hostname : " + this.dnsHostnameService.get() + "\n");
      System.out.println("Testing the new hostname entry...");
      HostnameTypes.TestStatusInfo testInfo = this.dnsHostnameService.test(this.dnsHostname);
      HostnameTypes.TestStatus testStatus = testInfo.getStatus();
      System.out.println("Hostname Test status : " + testStatus);
      Iterator var3 = testInfo.getMessages().iterator();

      while(var3.hasNext()) {
         HostnameTypes.Message testMsg = (HostnameTypes.Message)var3.next();
         System.out.println("Test Result : " + testMsg.getResult());
         System.out.println("Test Message : " + testMsg.getMessage());
      }

   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new HostNameWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option healthMsgOption = Option.builder().longOpt("dnsHostname").desc("OPTIONAL: Specify the hostname to be set for the server").argName("DNS_HOSTNAME").required(false).hasArg().build();
      List<Option> optionList = Arrays.asList(healthMsgOption);
      super.parseArgs(optionList, args);
      if (this.parsedOptions.get("dnsHostname") == null) {
         System.out.println("Value for dnsHostname is not provided, hence defaulting to provided server name.");

         try {
            this.dnsHostname = InetAddress.getByName((String)this.parsedOptions.get("server")).getHostName();
         } catch (UnknownHostException var5) {
            System.out.println("Unable to resolve hostname from provided server value, hence defaulting to testhost.com");
            this.dnsHostname = "testhost.com";
         }
      } else {
         this.dnsHostname = (String)this.parsedOptions.get("dnsHostname");
      }

   }
}
