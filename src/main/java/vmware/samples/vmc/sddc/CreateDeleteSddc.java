package vmware.samples.vmc.sddc;

import com.vmware.vapi.client.ApiClient;
import com.vmware.vmc.model.AwsSddcConfig;
import com.vmware.vmc.model.Sddc;
import com.vmware.vmc.model.Task;
import com.vmware.vmc.orgs.Sddcs;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.VmcSamplesAbstractBase;
import vmware.samples.common.authentication.VmcAuthenticationHelper;
import vmware.samples.vmc.helpers.VmcTaskHelper;

public class CreateDeleteSddc extends VmcSamplesAbstractBase {
   private Sddcs sddcsStub;
   private ApiClient apiClient;
   private String orgId;
   private String sddcName;
   private String sddcId;
   public static final int TASK_POLLING_DELAY_IN_MILLISECONDS = 500;
   public static final String SDDC_REGION = "US_WEST_2";
   public static final String SDDC_PROVIDER = "AWS";
   public static final int NUM_HOSTS = 4;

   protected void parseArgs(String[] args) {
      Option orgOption = Option.builder().longOpt("org_id").desc("Specify the organization id").argName("ORGANIZATION ID").required(true).hasArg().build();
      Option sddcOption = Option.builder().longOpt("sddc_name").desc("Specify the name of the sddc to be created").argName("SDDC NAME").required(true).hasArg().build();
      List<Option> optionList = Arrays.asList(orgOption, sddcOption);
      super.parseArgs(optionList, args);
      this.orgId = (String)this.parsedOptions.get("org_id");
      this.sddcName = (String)this.parsedOptions.get("sddc_name");
   }

   protected void setup() throws Exception {
      this.vmcAuthHelper = new VmcAuthenticationHelper();
      this.apiClient = this.vmcAuthHelper.newVmcClient(this.vmcServer, this.cspServer, this.refreshToken);
      this.sddcsStub = (Sddcs)this.apiClient.createStub(Sddcs.class);
   }

   protected void run() throws Exception {
      System.out.printf("Example: Create a SDDC %s in org %s", this.sddcName, this.orgId);
      String provider = System.getProperty("VMC_PROVIDER", "AWS");
      AwsSddcConfig sddcConfig = (new AwsSddcConfig.Builder("US_WEST_2", this.sddcName, provider, 4L)).build();
      Task createSddcTask = this.sddcsStub.create(this.orgId, sddcConfig);
      String taskId = createSddcTask.getId();
      System.out.printf("\nPoll the CREATE SDDC task (taskId = %s) :", taskId);
      boolean taskCompleted = VmcTaskHelper.pollTask(this.apiClient, this.orgId, taskId, 500);
      if (!taskCompleted) {
         System.out.println("CREATE SDDC task was either canceled or it failed. Exiting.");
         System.exit(1);
      }

      List<Sddc> sddcList = this.sddcsStub.list(this.orgId);
      Iterator var7 = sddcList.iterator();

      while(var7.hasNext()) {
         Sddc sddc = (Sddc)var7.next();
         if (sddc.getName().equals(this.sddcName)) {
            this.sddcId = sddc.getId();
            break;
         }
      }

   }

   protected void cleanup() throws Exception {
      System.out.printf("\n\nExample: Delete a SDDC %s in org %s", this.sddcName, this.orgId);
      Task deleteSddcTask = this.sddcsStub.delete(this.orgId, this.sddcId);
      String taskId = deleteSddcTask.getId();
      System.out.printf("\nPoll the DELETE SDDC task (taskId = %s) :", taskId);
      boolean taskCompleted = VmcTaskHelper.pollTask(this.apiClient, this.orgId, taskId, 500);
      if (!taskCompleted) {
         System.out.println("DELETE SDDC task was either canceled or it failed. Exiting.");
         System.exit(1);
      }

   }

   public static void main(String[] args) throws Exception {
      (new CreateDeleteSddc()).execute(args);
   }
}
