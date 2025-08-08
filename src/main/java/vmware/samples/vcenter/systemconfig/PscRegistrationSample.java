package vmware.samples.vcenter.systemconfig;

import com.vmware.vcenter.system_config.PscRegistration;
import java.util.Collections;
import vmware.samples.common.SamplesAbstractBase;

public class PscRegistrationSample extends SamplesAbstractBase {
   private PscRegistration pscRegistration;

   protected void setup() throws Exception {
      this.pscRegistration = (PscRegistration)this.vapiAuthHelper.getStubFactory().createStub(PscRegistration.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      System.out.println("Getting Platform Services Controller info for vCenter");
      System.out.println("Fully Qualified Domain Name of the Platform Services Controller node : " + this.pscRegistration.get().getAddress());
      System.out.println("HTTPS port address : " + this.pscRegistration.get().getHttpsPort());
      System.out.println("SSO Domain Name : " + this.pscRegistration.get().getSsoDomain());
   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new PscRegistrationSample()).execute(args);
   }

   protected void parseArgs(String[] args) {
      super.parseArgs(Collections.emptyList(), args);
   }
}
