package vmware.samples.vcenter.hvc;

import com.vmware.vcenter.hvc.Links;
import com.vmware.vcenter.hvc.LinksTypes;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class LinksClient extends SamplesAbstractBase {
   private String _foreignHostname;
   private String _foreignUsername;
   private String _foreignPassword;
   private String _foreignDomain;
   private String _foreignPort;
   private Links _linkProvider = null;
   private String linkId = null;

   protected void parseArgs(String[] args) {
      Option foreignHostOption = Option.builder().longOpt("foreignhost").desc("Foreign PSC hostname to link to.").argName("FOREIGN PSC HOSTNAME").required(true).hasArg().build();
      Option foreignUsernameOption = Option.builder().longOpt("foreignusername").desc("Administrator username for the foreign domain. Eg - Administrator").argName("FOREIGN USERNAME").required(true).hasArg().build();
      Option foreignPasswordOption = Option.builder().longOpt("foreignpassword").desc("Administrator password for the foreign domain.").required(true).argName("FOREIGN PASSWORD").hasArg().build();
      Option foreignDomainOption = Option.builder().longOpt("foreigndomain").desc("SSO Domain name for the foreign PSC. Eg - vsphere.local").argName("FOREIGN DOMAIN").required(true).hasArg().build();
      Option foreignPortOption = Option.builder().longOpt("foreignport").desc("OPTIONAL: Foreign HTTPS Port").argName("FOREIGN PORT").required(false).hasArg().build();
      List<Option> optionList = Arrays.asList(foreignHostOption, foreignUsernameOption, foreignPasswordOption, foreignDomainOption, foreignPortOption);
      super.parseArgs(optionList, args);
      this._foreignHostname = (String)this.parsedOptions.get("foreignhost");
      this._foreignUsername = (String)this.parsedOptions.get("foreignusername");
      this._foreignPassword = (String)this.parsedOptions.get("foreignpassword");
      this._foreignDomain = (String)this.parsedOptions.get("foreigndomain");
      this._foreignPort = (String)this.parsedOptions.get("foreignport");
   }

   protected void setup() throws Exception {
      this._linkProvider = (Links)this.vapiAuthHelper.getStubFactory().createStub(Links.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      LinksTypes.CreateSpec spec = new LinksTypes.CreateSpec();
      spec.setPscHostname(this._foreignHostname);
      spec.setUsername(this._foreignUsername);
      spec.setPassword(this._foreignPassword.toCharArray());
      spec.setDomainName(this._foreignDomain);
      if (this._foreignPort != null) {
         spec.setPort(this._foreignPort);
      }

      this.linkId = this._linkProvider.create(spec);
      System.out.println("Link successful. Link ID - " + this.linkId);
      System.out.println("Getting all the links.");
      List<LinksTypes.Summary> linkedDomains = this._linkProvider.list();
      Iterator var3 = linkedDomains.iterator();

      while(var3.hasNext()) {
         LinksTypes.Summary summary = (LinksTypes.Summary)var3.next();
         System.out.println("Link ID: " + summary.getLink() + ", Linked Domain: " + summary.getDisplayName());
      }

   }

   protected void cleanup() throws Exception {
      if (null != this.linkId) {
         this._linkProvider.delete(this.linkId);
         System.out.println("Link removed successful.");
      }

   }

   public static void main(String[] args) throws Exception {
      (new LinksClient()).execute(args);
   }
}
