package vmware.samples.appliance.services;

import com.vmware.appliance.Services;
import com.vmware.appliance.ServicesTypes;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class ServicesWorkflow extends SamplesAbstractBase {
   private Services applianceServicesApiStub;
   private String serviceName;
   private Map<String, ServicesTypes.Info> svcList;
   private ServicesTypes.Info svcInfo;

   protected void setup() throws Exception {
      this.applianceServicesApiStub = (Services)this.vapiAuthHelper.getStubFactory().createStub(Services.class, this.sessionStubConfig);
   }

   protected void formattedOutputDisplay(ServicesTypes.Info info, String serviceName) {
      System.out.println("Service: " + serviceName);
      System.out.println("Description: " + info.getDescription());
      System.out.println("State: " + info.getState());
      System.out.println("\n");
   }

   protected void run() throws Exception {
      System.out.println("#### Example: List Appliance Services:");
      this.svcList = this.applianceServicesApiStub.list();
      Iterator var1 = this.svcList.entrySet().iterator();

      while(var1.hasNext()) {
         Entry<String, ServicesTypes.Info> svc = (Entry)var1.next();
         this.formattedOutputDisplay((ServicesTypes.Info)svc.getValue(), (String)svc.getKey());
      }

      System.out.println("#### Example:  Stopping service " + this.serviceName + "\n");
      this.applianceServicesApiStub.stop(this.serviceName);
      this.formattedOutputDisplay(this.applianceServicesApiStub.get(this.serviceName), this.serviceName);
      System.out.println("#### Example: Starting service " + this.serviceName + "\n");
      this.applianceServicesApiStub.start(this.serviceName);
      this.formattedOutputDisplay(this.applianceServicesApiStub.get(this.serviceName), this.serviceName);
      System.out.println("#### Example: Restarting service " + this.serviceName + "\n");
      this.applianceServicesApiStub.restart(this.serviceName);
      System.out.println("#### Example: Getting service details for " + this.serviceName + "\n");
      this.formattedOutputDisplay(this.applianceServicesApiStub.get(this.serviceName), this.serviceName);
   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new ServicesWorkflow()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option serviceName = Option.builder().longOpt("svc_name").desc("REQUIRED: Specify servicename for all operations except list operation").argName("SERVICE_NAME").required(true).hasArg().build();
      List<Option> optionList = Arrays.asList(serviceName);
      super.parseArgs(optionList, args);
      this.serviceName = (String)this.parsedOptions.get("svc_name");
   }
}
