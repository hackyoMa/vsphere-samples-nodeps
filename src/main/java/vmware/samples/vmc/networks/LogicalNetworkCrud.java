package vmware.samples.vmc.networks;

import com.vmware.vapi.client.ApiClient;
import com.vmware.vmc.model.EdgeSummary;
import com.vmware.vmc.model.SddcNetwork;
import com.vmware.vmc.model.SddcNetworkAddressGroup;
import com.vmware.vmc.model.SddcNetworkAddressGroups;
import com.vmware.vmc.model.SddcNetworkDhcpConfig;
import com.vmware.vmc.model.SddcNetworkDhcpIpPool;
import com.vmware.vmc.orgs.sddcs.networks.Edges;
import com.vmware.vmc.orgs.sddcs.networks.Logical;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.VmcSamplesAbstractBase;
import vmware.samples.common.authentication.VmcAuthenticationHelper;

public class LogicalNetworkCrud extends VmcSamplesAbstractBase {
   private String orgId;
   private String sddcId;
   private String edgeId;
   private String networkId;
   private String networkName;
   private String primaryAddress;
   private String prefixLength;
   private String dhcpRange;
   private Edges edges;
   private Logical logicalNetwork;

   protected void parseArgs(String[] args) {
      Option orgOption = Option.builder().longOpt("org_id").desc("Specify the organization id").argName("ORGANIZATION ID").required(true).hasArg().build();
      Option sddcOption = Option.builder().longOpt("sddc_id").desc("Specify the SDDC id").argName("SDDC ID").required(true).hasArg().build();
      Option networkNameOption = Option.builder().longOpt("network_name").desc("Name of the new logical network").argName("NETWORK NAME").required(true).hasArg().build();
      Option subnetOption = Option.builder().longOpt("subnet").desc("Specify subnet of the logical network e.g. 192.168.52.1/24 ").argName("LOGICAL NETWORK SUBNET").required(true).hasArg().build();
      Option dhcpRangeOption = Option.builder().longOpt("dhcp_range").desc("Specify the DHCP IP range for the logical network e.g.192.168.52.2-192.168.52.10").argName("DHCP RANGE").required(true).hasArg().build();
      List<Option> optionList = Arrays.asList(orgOption, sddcOption, networkNameOption, subnetOption, dhcpRangeOption);
      super.parseArgs(optionList, args);
      this.orgId = (String)this.parsedOptions.get("org_id");
      this.sddcId = (String)this.parsedOptions.get("sddc_id");
      this.networkName = (String)this.parsedOptions.get("network_name");
      this.primaryAddress = ((String)this.parsedOptions.get("subnet")).split("/")[0];
      this.prefixLength = ((String)this.parsedOptions.get("subnet")).split("/")[1];
      this.dhcpRange = (String)this.parsedOptions.get("dhcp_range");
   }

   protected void setup() throws Exception {
      this.vmcAuthHelper = new VmcAuthenticationHelper();
      ApiClient vmcClient = this.vmcAuthHelper.newVmcClient(this.vmcServer, this.cspServer, this.refreshToken);
      this.edges = (Edges)vmcClient.createStub(Edges.class);
      this.logicalNetwork = (Logical)vmcClient.createStub(Logical.class);
   }

   protected void run() throws Exception {
      this.createLogicalNetwork();
      this.getLogicalNetwork();
   }

   private void createLogicalNetwork() {
      System.out.println("\n#### Example: Add a logical network to compute gateway");
      List<EdgeSummary> edgeList = this.edges.get(this.orgId, this.sddcId, "gatewayServices", (String)null, (Long)null, (Long)null, (Boolean)null, (String)null, (String)null, (String)null).getEdgePage().getData();
      this.edgeId = ((EdgeSummary)edgeList.get(1)).getId();
      List<SddcNetworkDhcpIpPool> dhcpPool = Collections.singletonList((new SddcNetworkDhcpIpPool.Builder()).setIpRange(this.dhcpRange).build());
      SddcNetwork network = (new SddcNetwork.Builder(this.networkName, this.edgeId)).setCgwName(this.networkName).setDhcpConfigs((new SddcNetworkDhcpConfig.Builder()).setIpPools(dhcpPool).build()).setSubnets((new SddcNetworkAddressGroups.Builder()).setAddressGroups(Collections.singletonList((new SddcNetworkAddressGroup.Builder()).setPrefixLength(this.prefixLength).setPrimaryAddress(this.primaryAddress).build())).build()).build();
      this.logicalNetwork.create(this.orgId, this.sddcId, network);
      System.out.printf("\nNew logical network %s added", this.networkName);
   }

   private void getLogicalNetwork() {
      System.out.println("\n#### Example: Display the Logical Network Specs");
      List<SddcNetwork> networks = this.logicalNetwork.get0(this.orgId, this.sddcId, (Long)null, (Long)null, (String)null, (Boolean)null).getData();
      Iterator var2 = networks.iterator();

      while(var2.hasNext()) {
         SddcNetwork network = (SddcNetwork)var2.next();
         if (network.getName().equals(this.networkName)) {
            this.networkId = network.getId();
            break;
         }
      }

      SddcNetwork sddcNetwork = this.logicalNetwork.get(this.orgId, this.sddcId, this.networkId);
      System.out.println(sddcNetwork);
   }

   private void deleteLogicalNetwork() {
      this.logicalNetwork.delete(this.orgId, this.sddcId, this.networkId);
   }

   protected void cleanup() throws Exception {
      if (this.networkId != null) {
         System.out.println("\n#### Example: Delete the Logical Network");
         this.deleteLogicalNetwork();
      }

   }

   public static void main(String[] args) throws Exception {
      (new LogicalNetworkCrud()).execute(args);
   }
}
