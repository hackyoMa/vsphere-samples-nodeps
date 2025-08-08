package vmware.samples.vcenter.vm.list;

import com.vmware.vcenter.VM;
import com.vmware.vcenter.VMTypes;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;
import vmware.samples.vcenter.helpers.ClusterHelper;
import vmware.samples.vcenter.helpers.DatacenterHelper;
import vmware.samples.vcenter.helpers.FolderHelper;

public class ListVMs extends SamplesAbstractBase {
   private VM vmService;
   private String vmFolderName;
   private String datacenterName;
   private String clusterName;

   protected void parseArgs(String[] args) {
      Option datacenterOption = Option.builder().longOpt("datacenter").desc("OPTIONAL: Specify the name of the Datacenter to list the Vms in it.").argName("DATACENTER").required(false).hasArg().build();
      Option vmFolderOption = Option.builder().longOpt("vmfolder").desc("OPTIONAL: Specify the name of the VM Folder to list the Vms in it.").argName("VM FOLDER").required(false).hasArg().build();
      Option clusterOption = Option.builder().longOpt("cluster").desc("OPTIONAL: Specify the name of the Cluster to list the Vms in it.").argName("CLUSTER").required(false).hasArg().build();
      List<Option> optionList = Arrays.asList(vmFolderOption, datacenterOption, clusterOption);
      super.parseArgs(optionList, args);
      this.vmFolderName = (String)this.parsedOptions.get("vmfolder");
      this.datacenterName = (String)this.parsedOptions.get("datacenter");
      this.clusterName = (String)this.parsedOptions.get("cluster");
   }

   protected void setup() throws Exception {
      this.vmService = (VM)this.vapiAuthHelper.getStubFactory().createStub(VM.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      VMTypes.FilterSpec.Builder bldr = new VMTypes.FilterSpec.Builder();
      if (null != this.datacenterName && !this.datacenterName.isEmpty()) {
         bldr.setDatacenters(Collections.singleton(DatacenterHelper.getDatacenter(this.vapiAuthHelper.getStubFactory(), this.sessionStubConfig, this.datacenterName)));
      }

      if (null != this.clusterName && !this.clusterName.isEmpty()) {
         bldr.setClusters(Collections.singleton(ClusterHelper.getCluster(this.vapiAuthHelper.getStubFactory(), this.sessionStubConfig, this.clusterName)));
      }

      if (null != this.vmFolderName && !this.vmFolderName.isEmpty()) {
         bldr.setFolders(Collections.singleton(FolderHelper.getFolder(this.vapiAuthHelper.getStubFactory(), this.sessionStubConfig, this.vmFolderName)));
      }

      List<VMTypes.Summary> vmList = this.vmService.list(bldr.build());
      System.out.println("----------------------------------------");
      System.out.println("List of VMs");
      Iterator var3 = vmList.iterator();

      while(var3.hasNext()) {
         VMTypes.Summary vmSummary = (VMTypes.Summary)var3.next();
         System.out.println(vmSummary);
      }

      System.out.println("----------------------------------------");
   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new ListVMs()).execute(args);
   }
}
