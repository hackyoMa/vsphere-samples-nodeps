package vmware.samples.appliance.timezone;

import com.vmware.appliance.system.time.Timezone;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;

public class TimeZoneSample extends SamplesAbstractBase {
   private Timezone timeZone;
   private String timeZoneName;

   protected void parseArgs(String[] args) {
      Option timeZoneOption = Option.builder().required(true).hasArg().argName("TIME_ZONE").longOpt("timezone").desc("TimeZone to set on appliance").build();
      List<Option> optionList = Arrays.asList(timeZoneOption);
      super.parseArgs(optionList, args);
      this.timeZoneName = (String)this.parsedOptions.get("timezone");
   }

   protected void setup() throws Exception {
      this.timeZone = (Timezone)this.vapiAuthHelper.getStubFactory().createStub(Timezone.class, this.sessionStubConfig);
   }

   protected void run() throws Exception {
      System.out.println("Setting the appliance timeZone as : " + this.timeZoneName);
      this.timeZone.set(this.timeZoneName);
      System.out.println("Timezone is set as : " + this.timeZone.get());
   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new TimeZoneSample()).execute(args);
   }
}
