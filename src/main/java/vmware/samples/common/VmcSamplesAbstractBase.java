package vmware.samples.common;

import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.protocol.HttpConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.ParseException;
import org.apache.commons.configuration.ConfigurationException;
import vmware.samples.common.authentication.VmcAuthenticationHelper;

public abstract class VmcSamplesAbstractBase {
   protected String vmcServer;
   protected String cspServer;
   protected String refreshToken;
   protected boolean clearData;
   protected String configFile;
   protected VmcAuthenticationHelper vmcAuthHelper;
   protected StubConfiguration sessionStubConfig;
   protected Map<String, Object> parsedOptions = null;

   protected void parseArgs(List<Option> sampleOptions, String[] args) {
      ParametersHelper paramsHelper = null;

      try {
         Option vmcServerOption = Option.builder().required(false).hasArg().argName("VMC SERVER").longOpt("vmcserver").desc("OPTIONAL: hostname of VMC Server").build();
         Option cspServerOption = Option.builder().required(false).hasArg().argName("CSP SERVER").longOpt("cspserver").desc("OPTIONAL: hostname of CSP Server").build();
         Option refreshTokenOption = Option.builder().required(true).hasArg().argName("REFRESH TOKEN").longOpt("refreshtoken").desc("refresh token for getting an access token").build();
         Option cleardataOption = Option.builder().required(false).longOpt("cleardata").type(Boolean.class).desc("OPTIONAL: Specify this option to undo all persistent results of running the sample.").build();
         Option configFileOption = Option.builder().required(false).hasArg().argName("CONFIGURATION FILE").longOpt("config-file").desc("OPTIONAL: Absolute path to  the configuration file containing the sample options.\nNOTE: Parameters can be specified either in the configuration file or on the command line. Command line parameters will override values specified in the configuration file.").build();
         List<Option> optionList = new ArrayList(Arrays.asList(configFileOption, refreshTokenOption, vmcServerOption, cspServerOption));
         optionList.addAll(sampleOptions);
         optionList.addAll(Arrays.asList(cleardataOption));
         paramsHelper = new ParametersHelper(optionList);
         this.parsedOptions = paramsHelper.parse(args, this.getClass().getName());
         this.refreshToken = (String)this.parsedOptions.get("refreshtoken");
         Object clearDataObj = this.parsedOptions.get("cleardata");
         if (clearDataObj != null) {
            this.clearData = (Boolean)clearDataObj;
         } else {
            this.clearData = false;
         }

         this.configFile = this.parsedOptions.get("config-file") != null ? (String)this.parsedOptions.get("config-file") : null;
         Object vmcServerObj = this.parsedOptions.get("vmcserver");
         if (vmcServerObj != null) {
            this.vmcServer = (String)vmcServerObj;
         } else {
            this.vmcServer = "vmc.vmware.com";
         }

         Object cspServerObj = this.parsedOptions.get("cspserver");
         if (cspServerObj != null) {
            this.cspServer = (String)cspServerObj;
         } else {
            this.cspServer = "console.cloud.vmware.com";
         }
      } catch (ParseException var13) {
         System.out.println(var13.getMessage());
         System.exit(0);
      } catch (ConfigurationException var14) {
         System.out.println(var14.getMessage());
         System.exit(0);
      } catch (Exception var15) {
         var15.printStackTrace();
         System.exit(0);
      }

   }

   public String getVmcServer() {
      return this.vmcServer;
   }

   public String getCspServer() {
      return this.cspServer;
   }

   public String getRefreshToken() {
      return this.refreshToken;
   }

   public boolean isClearData() {
      return this.clearData;
   }

   public String getConfigFile() {
      return this.configFile;
   }

   public Map<String, Object> getParsedOptions() {
      return this.parsedOptions;
   }

   protected abstract void parseArgs(String[] var1);

   protected abstract void setup() throws Exception;

   protected abstract void run() throws Exception;

   protected abstract void cleanup() throws Exception;

   protected HttpConfiguration buildHttpConfiguration() throws Exception {
      HttpConfiguration httpConfig = (new HttpConfiguration.Builder()).getConfig();
      return httpConfig;
   }

   protected void logout() throws Exception {
   }

   protected void execute(String[] args) throws Exception {
      this.parseArgs(args);
      this.setup();
      this.run();
      if (this.clearData) {
         this.cleanup();
      }

   }
}
