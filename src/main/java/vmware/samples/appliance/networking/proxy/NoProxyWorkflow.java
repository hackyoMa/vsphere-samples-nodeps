package vmware.samples.appliance.networking.proxy;

import com.vmware.appliance.networking.NoProxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class NoProxyWorkflow extends SamplesAbstractBase {
   private NoProxy noProxyService;
   private List<String> noProxyServers;
   private List<String> initialServerList;

   protected void setup() throws Exception {
      this.noProxyService = (NoProxy)this.vapiAuthHelper.getStubFactory().createStub(NoProxy.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      System.out.println("Existing list of servers that should not be accessed via the proxy server...");
      this.initialServerList = this.noProxyService.get();
      System.out.println(this.initialServerList);
      System.out.println("Excluding " + this.noProxyServers + " from proxy...");
      this.noProxyService.set(this.noProxyServers);
      System.out.println("New list of servers that should not be accessed via the proxy server");
      System.out.println(this.noProxyService.get());
   }

   protected void cleanup() throws Exception {
      System.out.println("\nCleaning up no proxy configuration...");
      if (this.initialServerList.isEmpty()) {
         this.noProxyService.set(new ArrayList());
      } else {
         this.noProxyService.set(this.initialServerList);
      }

      System.out.println(this.noProxyService.get());
   }

   public static void main(String[] args) throws Exception {
      (new NoProxyWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option noProxyOption = Option.builder().longOpt("noProxyServers").desc("REQUIRED: Specify the servers to be excluded from proxy (Hostname/IP).").argName("NO_PROXY_SERVERS").required(true).hasArgs().build();
      List<Option> optionList = Arrays.asList(noProxyOption);
      super.parseArgs(optionList, args);
      String noProxy = (String)this.parsedOptions.get("noProxyServers");
      this.noProxyServers = Arrays.asList(noProxy.split(","));
   }
}
