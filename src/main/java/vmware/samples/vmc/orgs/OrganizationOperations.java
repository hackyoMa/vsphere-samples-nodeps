package vmware.samples.vmc.orgs;

import com.vmware.vapi.client.ApiClient;
import com.vmware.vmc.Orgs;
import com.vmware.vmc.model.Organization;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.VmcSamplesAbstractBase;
import vmware.samples.common.authentication.VmcAuthenticationHelper;

public class OrganizationOperations extends VmcSamplesAbstractBase {
   private Orgs orgsStub;

   protected void parseArgs(String[] args) {
      List<Option> optionList = Collections.emptyList();
      super.parseArgs(optionList, args);
   }

   protected void setup() throws Exception {
      this.vmcAuthHelper = new VmcAuthenticationHelper();
      ApiClient apiClient = this.vmcAuthHelper.newVmcClient(this.vmcServer, this.cspServer, this.refreshToken);
      this.orgsStub = (Orgs)apiClient.createStub(Orgs.class);
   }

   protected void run() throws Exception {
      List<Organization> currentUserOrgs = this.orgsStub.list();
      Iterator var2 = currentUserOrgs.iterator();

      while(var2.hasNext()) {
         Organization org = (Organization)var2.next();
         System.out.printf("\nPrinting details for ORG (ORG ID=%s, ORG NAME=%s)\n", org.getId(), org.getDisplayName());
         System.out.println(currentUserOrgs);
      }

   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new OrganizationOperations()).execute(args);
   }
}
