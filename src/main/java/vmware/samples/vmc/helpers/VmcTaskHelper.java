package vmware.samples.vmc.helpers;

import com.vmware.vapi.client.ApiClient;
import com.vmware.vmc.model.Task;
import com.vmware.vmc.orgs.Tasks;

public class VmcTaskHelper {
   public static boolean pollTask(ApiClient apiClient, String orgId, String taskId, int x) throws InterruptedException {
      Tasks tasksStub = (Tasks)apiClient.createStub(Tasks.class);
      System.out.println();

      while(true) {
         Thread.sleep((long)x);
         Task task = tasksStub.get(orgId, taskId);
         String taskStatus = "Task Status = " + task.getStatus();
         String taskPhaseInProgress = task.getPhaseInProgress() != "" ? ", Task Phase = " + task.getPhaseInProgress() : "";
         System.out.println(taskStatus + taskPhaseInProgress);
         String var8 = task.getStatus();
         byte var9 = -1;
         switch(var8.hashCode()) {
         case 108966002:
            if (var8.equals("FINISHED")) {
               var9 = 2;
            }
            break;
         case 659453081:
            if (var8.equals("CANCELED")) {
               var9 = 0;
            }
            break;
         case 2066319421:
            if (var8.equals("FAILED")) {
               var9 = 1;
            }
         }

         switch(var9) {
         case 0:
            return false;
         case 1:
            return false;
         case 2:
            return true;
         }
      }
   }
}
