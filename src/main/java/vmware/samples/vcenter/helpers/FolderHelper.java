package vmware.samples.vcenter.helpers;

import com.vmware.vapi.bindings.StubConfiguration;
import com.vmware.vapi.bindings.StubFactory;
import com.vmware.vcenter.Folder;
import com.vmware.vcenter.FolderTypes;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class FolderHelper {
   public static String getFolder(StubFactory stubFactory, StubConfiguration sessionStubConfig, String datacenterName, String folderName) {
      Folder folderService = (Folder)stubFactory.createStub(Folder.class, sessionStubConfig);
      Set<String> vmFolders = Collections.singleton(folderName);
      FolderTypes.FilterSpec.Builder vmFolderFilterSpecBuilder = (new FolderTypes.FilterSpec.Builder()).setNames(vmFolders);
      if (null != datacenterName) {
         Set<String> datacenters = Collections.singleton(DatacenterHelper.getDatacenter(stubFactory, sessionStubConfig, datacenterName));
         vmFolderFilterSpecBuilder.setDatacenters(datacenters);
      }

      List<FolderTypes.Summary> folderSummaries = folderService.list(vmFolderFilterSpecBuilder.build());

      assert folderSummaries.size() > 0 : "Folder " + folderName + "not found in datacenter: " + datacenterName;

      return ((FolderTypes.Summary)folderSummaries.get(0)).getFolder();
   }

   public static String getFolder(StubFactory stubFactory, StubConfiguration sessionStubConfig, String vmFolderName) {
      return getFolder(stubFactory, sessionStubConfig, (String)null, vmFolderName);
   }
}
