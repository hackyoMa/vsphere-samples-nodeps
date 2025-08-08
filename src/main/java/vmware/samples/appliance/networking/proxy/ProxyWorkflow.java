package vmware.samples.appliance.networking.proxy;

import com.vmware.appliance.networking.Proxy;
import com.vmware.appliance.networking.ProxyTypes;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.apache.commons.cli.Option;
import vmware.samples.appliance.helpers.NetworkingHelper;
import vmware.samples.common.SamplesAbstractBase;

public class ProxyWorkflow extends SamplesAbstractBase {
   private Proxy proxyService;
   private String protocol;
   private String proxyServer;
   private long port;
   private boolean enabled;
   private String proxyUsername = null;
   private String proxyPassword = null;
   private String testHost = null;

   protected void setup() throws Exception {
      this.proxyService = (Proxy)this.vapiAuthHelper.getStubFactory().createStub(Proxy.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      Map<ProxyTypes.Protocol, ProxyTypes.Config> proxyList = this.proxyService.list();
      NetworkingHelper.printProxyDetails(proxyList);
      ProxyTypes.Config cfg = new ProxyTypes.Config();
      cfg.setEnabled(this.enabled);
      cfg.setServer(this.proxyServer);
      cfg.setPort(this.port);
      if (this.proxyUsername != null) {
         cfg.setUsername(this.proxyUsername);
         cfg.setPassword(this.proxyPassword.toCharArray());
      }

      System.out.println("Setting proxy server configuration...");
      this.proxyService.set(this.protocol, cfg);
      NetworkingHelper.printProxyDetail(this.protocol, this.proxyService.get(this.protocol));
      if (this.testHost != null) {
         System.out.println("Testing host : '" + this.testHost + "' is reachable through proxy server : '" + cfg.getServer() + "'...");
         ProxyTypes.TestResult result = this.proxyService.test(this.testHost, this.protocol, cfg);
         System.out.println("Server status : " + result.getStatus());
         System.out.println("Result Message : " + result.getMessage().getDefaultMessage());
         System.out.println();
      }

   }

   protected void cleanup() throws Exception {
      System.out.println("Deleting proxy configuration for protocol : " + this.protocol);
      this.proxyService.delete(this.protocol);
      NetworkingHelper.printProxyDetail(this.protocol, this.proxyService.get(this.protocol));
   }

   public static void main(String[] args) throws Exception {
      (new ProxyWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option protocolOption = Option.builder().longOpt("protocol").desc("REQUIRED: Specify the protocol (HTTP/HTTPS/FTP) for which proxy has to be set.").argName("PROXY_PROTOCOL").required(true).hasArgs().build();
      Option proxyEnabledOption = Option.builder().longOpt("enabled").desc("REQUIRED: Specify whether the proxy has to be enabled or not").argName("PROXY_ENABLED").required(true).hasArgs().build();
      Option proxyServerOption = Option.builder().longOpt("proxyServer").desc("OPTIONAL: Specify the proxy server name (Hostname/IP).").argName("PROXY_SERVER").required(false).hasArgs().build();
      Option proxyPortOption = Option.builder().longOpt("proxyPort").desc("OPTIONAL: Specify the proxy port number.").argName("PROXY_PORT").required(false).hasArgs().build();
      Option proxyUsernameOption = Option.builder().longOpt("proxyUsername").desc("OPTIONAL: Specify the proxy username, if authentication is required to connect to the proxy.").argName("PROXY_USERNAME").required(false).hasArgs().build();
      Option proxyPasswordOption = Option.builder().longOpt("proxyPassword").desc("OPTIONAL: Specify the proxy password.").argName("PROXY_PASSWORD").required(false).hasArgs().build();
      Option testHostOption = Option.builder().longOpt("testHost").desc("OPTIONAL: Specify the test host to connect to to test the proxy.").argName("TEST_HOST").required(false).hasArgs().build();
      List<Option> optionList = Arrays.asList(protocolOption, proxyEnabledOption, proxyServerOption, proxyPortOption, proxyUsernameOption, proxyPasswordOption, testHostOption);
      super.parseArgs(optionList, args);
      this.protocol = (String)this.parsedOptions.get("protocol");
      this.enabled = Boolean.parseBoolean((String)this.parsedOptions.get("enabled"));
      if (this.enabled) {
         if (this.parsedOptions.get("proxyServer") == null) {
            System.out.println("Please provide a value for proxyServer option");
            System.exit(0);
         }

         if (this.parsedOptions.get("proxyPort") == null) {
            System.out.println("Please provide a value for proxyPort option");
            System.exit(0);
         }

         this.proxyServer = (String)this.parsedOptions.get("proxyServer");
         this.port = Long.parseLong((String)this.parsedOptions.get("proxyPort"));
         if (this.parsedOptions.get("testHost") != null) {
            this.testHost = (String)this.parsedOptions.get("testHost");
         } else {
            System.out.println("Value for testHost is not provided, defaulting to www.google.com");
            this.testHost = "www.google.com";
         }

         if (this.parsedOptions.get("proxyUsername") != null) {
            this.proxyUsername = (String)this.parsedOptions.get("proxyUsername");
            if (this.parsedOptions.get("proxyPassword") == null) {
               System.out.println("Please provide a value for proxyPassword option");
               System.exit(0);
            } else {
               this.proxyPassword = (String)this.parsedOptions.get("proxyPassword");
            }
         }
      }

   }
}
