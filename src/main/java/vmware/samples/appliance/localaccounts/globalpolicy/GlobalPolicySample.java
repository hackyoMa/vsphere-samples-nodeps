package vmware.samples.appliance.localaccounts.globalpolicy;

import com.vmware.appliance.local_accounts.Policy;
import com.vmware.appliance.local_accounts.PolicyTypes;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class GlobalPolicySample extends SamplesAbstractBase {
   private Policy localAccountsPolicy;
   private PolicyTypes.Info policyParamInfo;
   private long maxDays;
   private long minDays;
   private long warnDays;

   protected void parseArgs(String[] args) {
      Option max_days = Option.builder().required(false).hasArg().argName("MAX_DAYS").longOpt("maxDays").desc("OPTIONAL:max days to be set to localaccounts globalpolicy").build();
      Option min_days = Option.builder().required(false).hasArg().argName("MIN_DAYS").longOpt("minDays").desc("OPTIONAL:min days to be set to localaccounts globalpolicy").build();
      Option warn_days = Option.builder().required(false).hasArg().argName("WARN_DAYS").longOpt("warnDays").desc("OPTIONAL:warn days to be set to localaccounts globalpolicy").build();
      List<Option> optionList = Arrays.asList(max_days, min_days, warn_days);
      super.parseArgs(optionList, args);
      if (this.parsedOptions.containsKey("maxDays")) {
         if (this.parsedOptions.get("maxDays") == null) {
            System.out.println("Provide value for option maxDays:");
            System.exit(0);
         } else {
            this.maxDays = Long.parseLong((String)this.parsedOptions.get("maxDays"));
         }
      }

      if (this.parsedOptions.containsKey("minDays")) {
         if (this.parsedOptions.get("minDays") == null) {
            System.out.println("Provide value for option minDays:");
            System.exit(0);
         } else {
            this.minDays = Long.parseLong((String)this.parsedOptions.get("minDays"));
         }
      }

      if (this.parsedOptions.containsKey("warnDays")) {
         if (this.parsedOptions.get("warnDays") == null) {
            System.out.println("Provide value for option warnDays:");
            System.exit(0);
         } else {
            this.warnDays = Long.parseLong((String)this.parsedOptions.get("warnDays"));
         }
      }

   }

   protected void setup() throws Exception {
      this.localAccountsPolicy = (Policy)this.vapiAuthHelper.getStubFactory().createStub(Policy.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      this.policyParamInfo = new PolicyTypes.Info();
      this.policyParamInfo.setMaxDays(this.maxDays);
      this.policyParamInfo.setMinDays(this.minDays);
      this.policyParamInfo.setWarnDays(this.warnDays);
      System.out.println("Setting values now as per passed parameters maxDays:" + this.maxDays + ", minDays:" + this.minDays + ", warnDays:" + this.warnDays);
      this.localAccountsPolicy.set(this.policyParamInfo);
      System.out.println("Values which are set are displayed below after get call:");
      System.out.println("Maximum number of days between password change:" + this.localAccountsPolicy.get().getMaxDays());
      System.out.println("Minimum number of days between password change:" + this.localAccountsPolicy.get().getMinDays());
      System.out.println("Number of days of warning before password expires:" + this.localAccountsPolicy.get().getWarnDays());
   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new GlobalPolicySample()).execute(args);
   }
}
