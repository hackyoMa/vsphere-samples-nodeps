package vmware.samples.sso.externalpsc;

import com.vmware.cis.tagging.Tag;
import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.protocol.HttpConfiguration;
import com.vmware.vapi.saml.SamlToken;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;
import vmware.samples.common.authentication.VapiAuthenticationHelper;
import vmware.samples.sso.LookupServiceHelper;
import vmware.samples.sso.SsoHelper;

public class ExternalPscSsoWorkflow extends SamplesAbstractBase {
   private String lookupServiceUrl;
   private Tag taggingService;
   public static final String SSO_PATH = "/sts/STSService";

   public void parseArgs(String[] args) {
      Option lookupServiceUrlOption = Option.builder().longOpt("lookupserviceurl").desc("url of the lookup service").argName("LOOKUP SERVICE URL").required(true).hasArg().build();
      List<Option> optionList = Arrays.asList(lookupServiceUrlOption);
      super.parseArgs(optionList, args);
      this.lookupServiceUrl = (String)this.parsedOptions.get("lookupserviceurl");
   }

   protected void setup() throws Exception {
   }

   public void run() throws Exception {
      System.out.println("\n\n#### Example: Login to vCenter server with external Platform Services Controller.");
      this.vapiAuthHelper = new VapiAuthenticationHelper();
      HttpConfiguration httpConfig = this.buildHttpConfiguration();
      System.out.println("\nStep 1: Connect to the lookup service on the Platform Services Controller node.");
      LookupServiceHelper lookupServiceHelper = new LookupServiceHelper(this.lookupServiceUrl);
      System.out.println("\nStep 2: Discover the Single Sign-On service URL from lookup service.");
      String ssoUrl = lookupServiceHelper.findSsoUrl();
      System.out.println("\nStep 3: Connect to the Single Sign-On URL and retrieve the SAML bearer token.");
      SamlToken samlBearerToken = SsoHelper.getSamlBearerToken(ssoUrl, this.username, this.password);
      System.out.println("\nStep 4. Login to vAPI services using the SAML bearer token.");
      StubConfiguration sessionStubConfig = this.vapiAuthHelper.loginBySamlBearerToken(this.server, samlBearerToken, httpConfig);
      System.out.println("\nStep 5: Perform certain tasks using the vAPI services.");
      this.taggingService = (Tag)this.vapiAuthHelper.getStubFactory().createStub(Tag.class, sessionStubConfig);
      System.out.println("\nListing all tags on the vcenter server..");
      List<String> tagList = this.taggingService.list();
      if (tagList.isEmpty()) {
         System.out.println("\nNo tags found !");
      } else {
         System.out.println("\nTag Name\tTag Description");
         Iterator var7 = tagList.iterator();

         while(var7.hasNext()) {
            String tagId = (String)var7.next();
            System.out.println(this.taggingService.get(tagId).getName() + "\t" + this.taggingService.get(tagId).getDescription());
         }
      }

      this.vapiAuthHelper.logout();
   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      ExternalPscSsoWorkflow externalPscSsoWorkflow = null;
      externalPscSsoWorkflow = new ExternalPscSsoWorkflow();
      externalPscSsoWorkflow.parseArgs(args);
      externalPscSsoWorkflow.run();
   }
}
