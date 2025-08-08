package vmware.samples.sso.embeddedpsc;

import com.vmware.cis.tagging.Tag;
import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.protocol.HttpConfiguration;
import com.vmware.vapi.saml.SamlToken;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import vmware.samples.common.SamplesAbstractBase;
import vmware.samples.common.authentication.VapiAuthenticationHelper;
import vmware.samples.sso.SsoHelper;

public class EmbeddedPscSsoWorkflow extends SamplesAbstractBase {
   private Tag taggingService;
   public static final String SSO_PATH = "/sts/STSService";

   public void parseArgs(String[] args) {
      super.parseArgs(Collections.emptyList(), args);
   }

   protected void setup() throws Exception {
   }

   public void run() throws Exception {
      System.out.println("\n\n#### Example: Login to vCenter server with embedded Platform Services Controller");
      this.vapiAuthHelper = new VapiAuthenticationHelper();
      String ssoUrl = "https://" + this.server + "/sts/STSService";
      HttpConfiguration httpConfig = this.buildHttpConfiguration();
      System.out.println("\nStep 1: Connect to the Single Sign-On URL and retrieve the SAML bearer token.");
      SamlToken samlBearerToken = SsoHelper.getSamlBearerToken(ssoUrl, this.username, this.password);
      System.out.println("\nStep 2. Login to vAPI services using the SAML bearer token.");
      StubConfiguration sessionStubConfig = this.vapiAuthHelper.loginBySamlBearerToken(this.server, samlBearerToken, httpConfig);
      System.out.println("\nStep 3: Perform certain tasks using the vAPI services.");
      this.taggingService = (Tag)this.vapiAuthHelper.getStubFactory().createStub(Tag.class, sessionStubConfig);
      System.out.println("\nListing all tags on the vcenter server..");
      List<String> tagList = this.taggingService.list();
      if (tagList.isEmpty()) {
         System.out.println("\nNo tags found !");
      } else {
         System.out.println("\nTag Name\tTag Description");
         Iterator var6 = tagList.iterator();

         while(var6.hasNext()) {
            String tagId = (String)var6.next();
            System.out.println(this.taggingService.get(tagId).getName() + "\t" + this.taggingService.get(tagId).getDescription());
         }
      }

      this.vapiAuthHelper.logout();
   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      EmbeddedPscSsoWorkflow embeddedPscSsoWorkflow = null;
      embeddedPscSsoWorkflow = new EmbeddedPscSsoWorkflow();
      embeddedPscSsoWorkflow.parseArgs(args);
      embeddedPscSsoWorkflow.run();
   }
}
