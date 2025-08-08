package vmware.samples.vcenter.hvc;

import com.vmware.vcenter.hvc.management.Administrators;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class AdministratorClient extends SamplesAbstractBase {
   private String _groupName = null;
   private Administrators _administratorProvider = null;

   protected void parseArgs(String[] args) {
      Option groupNameOption = Option.builder().longOpt("groupname").desc("Group name to be added to CloudAdminGroup group. eg - admingroup@coke.com").argName("GROUP NAME").required(true).hasArg().build();
      List<Option> optionList = Arrays.asList(groupNameOption);
      super.parseArgs(optionList, args);
      this._groupName = (String)this.parsedOptions.get("groupname");
   }

   protected void setup() throws Exception {
      this._administratorProvider = (Administrators)this.vapiAuthHelper.getStubFactory().createStub(Administrators.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      this._administratorProvider.add(this._groupName);
      System.out.println("Group added successful.");
      System.out.println("Getting all the groups under CloudAdminGroup.");
      Set<String> groups = this._administratorProvider.get();
      Iterator var2 = groups.iterator();

      while(var2.hasNext()) {
         String groupName = (String)var2.next();
         System.out.println("Group: " + groupName);
      }

   }

   protected void cleanup() throws Exception {
      if (null != this._groupName) {
         this._administratorProvider.remove(this._groupName);
         System.out.println("Group removed successful.");
      }

   }

   public static void main(String[] args) throws Exception {
      (new AdministratorClient()).execute(args);
   }
}
