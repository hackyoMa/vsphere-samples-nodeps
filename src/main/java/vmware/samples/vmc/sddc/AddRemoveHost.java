package vmware.samples.vmc.sddc;

import com.vmware.vapi.client.ApiClient;
import com.vmware.vmc.model.EsxConfig;
import com.vmware.vmc.model.Task;
import com.vmware.vmc.orgs.sddcs.Esxs;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.VmcSamplesAbstractBase;
import vmware.samples.common.authentication.VmcAuthenticationHelper;
import vmware.samples.vmc.helpers.VmcTaskHelper;

public class AddRemoveHost extends VmcSamplesAbstractBase {
   private Esxs esxsStub;
   private ApiClient apiClient;
   private String orgId;
   private String sddcId;
   private String numHosts;
   public static final String ADD_HOST_ACTION = "add";
   public static final String REMOVE_HOST_ACTION = "remove";
   public static final int TASK_POLLING_DELAY_IN_MILLISECONDS = 1000;

   protected void parseArgs(String[] args) {
      Option orgOption = Option.builder().longOpt("org_id").desc("Specify the organization id").argName("ORGANIZATION ID").required(true).hasArg().build();
      Option sddcOption = Option.builder().longOpt("sddc_id").desc("Specify the SDDC id").argName("SDDC ID").required(true).hasArg().build();
      Option numHostsOption = Option.builder().longOpt("num_hosts").desc("Specify the number of ESX hosts").argName("NUMBER OF ESX HOSTS").required(true).hasArg().build();
      List<Option> optionList = Arrays.asList(orgOption, sddcOption, numHostsOption);
      super.parseArgs(optionList, args);
      this.orgId = (String)this.parsedOptions.get("org_id");
      this.sddcId = (String)this.parsedOptions.get("sddc_id");
      this.numHosts = (String)this.parsedOptions.get("num_hosts");
   }

   protected void setup() throws Exception {
      this.vmcAuthHelper = new VmcAuthenticationHelper();
      this.apiClient = this.vmcAuthHelper.newVmcClient(this.vmcServer, this.cspServer, this.refreshToken);
      this.esxsStub = (Esxs)this.apiClient.createStub(Esxs.class);
   }

   protected void run() throws Exception {
      int num_of_hosts = this.numHosts.isEmpty() ? 1 : Integer.parseInt(this.numHosts);
      EsxConfig esxConfig = (new EsxConfig.Builder((long)num_of_hosts)).build();
      System.out.printf("Example: Adding a host to SDDC (SDDC ID=%s)", this.sddcId);
      Task addTask = null;
      addTask = this.esxsStub.create(this.orgId, this.sddcId, esxConfig, "add");
      String taskId = addTask.getId();
      System.out.printf("\nPoll the ADD HOST task (taskId = %s) :", taskId);
      boolean taskCompleted = VmcTaskHelper.pollTask(this.apiClient, this.orgId, taskId, 1000);
      if (!taskCompleted) {
         System.out.println("Add task was either canceled or it failed. Exiting.");
         System.exit(1);
      }

   }

   protected void cleanup() throws Exception {
      int num_of_hosts = this.numHosts.isEmpty() ? 1 : Integer.parseInt(this.numHosts);
      EsxConfig esxConfig = (new EsxConfig.Builder((long)num_of_hosts)).build();
      System.out.printf("\n\nExample: Removing a host from an SDDC (SDDC ID=%s)", this.sddcId);
      Task removeTask = this.esxsStub.create(this.orgId, this.sddcId, esxConfig, "remove");
      String taskId = removeTask.getId();
      System.out.printf("\nPoll the REMOVE HOST task (taskId = %s) :", taskId);
      VmcTaskHelper.pollTask(this.apiClient, this.orgId, taskId, 1000);
   }

   public static void main(String[] args) throws Exception {
      (new AddRemoveHost()).execute(args);
   }
}
