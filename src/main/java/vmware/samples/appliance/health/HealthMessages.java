package vmware.samples.appliance.health;

import com.vmware.appliance.Health;
import com.vmware.appliance.Notification;
import com.vmware.vapi.std.LocalizableMessage;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class HealthMessages extends SamplesAbstractBase {
   private Health healthService;
   private String item;

   protected void setup() throws Exception {
      this.healthService = (Health)this.vapiAuthHelper.getStubFactory().createStub(Health.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      List<Notification> messages = this.healthService.messages(this.item);
      if (messages.isEmpty()) {
         System.out.println("No health alarms for : " + this.item);
      } else {
         System.out.println("Health Alarms");
         System.out.println("-------------\n");
         Iterator var2 = messages.iterator();

         while(var2.hasNext()) {
            Notification message = (Notification)var2.next();
            System.out.println("-------------------------------------------------------");
            System.out.println("Alert time : " + message.getTime().getTime().toString());
            System.out.println("Alert message Id: " + message.getId());
            LocalizableMessage msg = message.getMessage();
            System.out.println("Alert message : " + msg.getDefaultMessage());
            LocalizableMessage resolution = message.getResolution();
            System.out.println("Resolution : " + resolution.getDefaultMessage());
            System.out.println("--------------------------------------------------------");
         }
      }

   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new HealthMessages()).execute(args);
   }

   protected void parseArgs(String[] args) {
      Option healthMsgOption = Option.builder().longOpt("item").desc("REQUIRED: Specify the name of health item to view the messages.").argName("ITEM").required(true).hasArg().build();
      List<Option> optionList = Arrays.asList(healthMsgOption);
      super.parseArgs(optionList, args);
      this.item = (String)this.parsedOptions.get("item");
   }
}
