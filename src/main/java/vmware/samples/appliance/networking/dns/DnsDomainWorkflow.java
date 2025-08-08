package vmware.samples.appliance.networking.dns;

import com.vmware.appliance.networking.dns.Domains;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class DnsDomainWorkflow extends SamplesAbstractBase {
   private Domains domainService;
   private String[] dnsDomains;
   private List<String> initialDomains;

   protected void setup() throws Exception {
      this.domainService = (Domains)this.vapiAuthHelper.getStubFactory().createStub(Domains.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      this.initialDomains = this.domainService.list();
      System.out.println("Existing DNS domains : " + this.initialDomains + "\n");
      System.out.println("Adding domain " + this.dnsDomains[0] + " to the DNS domains...");
      this.domainService.add(this.dnsDomains[0]);
      System.out.println("New list of DNS domains : " + this.domainService.list() + "\n");
      System.out.println("Setting " + Arrays.asList(this.dnsDomains) + " as DNS domains...");
      this.domainService.set(Arrays.asList(this.dnsDomains));
      System.out.println("New DNS domains list : " + this.domainService.list());
   }

   protected void cleanup() throws Exception {
      System.out.println("\nCleaning up DNS domain settings...");
      this.domainService.set(this.initialDomains);
   }

   public static void main(String[] args) throws Exception {
      (new DnsDomainWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option dnsDomainsOption = Option.builder().longOpt("dnsDomains").desc("REQUIRED: Specify the DNS domain names as comma separated value").argName("DNS_DOMAIN_NAMES").required(true).hasArgs().build();
      List<Option> optionList = Arrays.asList(dnsDomainsOption);
      super.parseArgs(optionList, args);
      String serverNames = (String)this.parsedOptions.get("dnsDomains");
      this.dnsDomains = serverNames.split(",");
   }
}
