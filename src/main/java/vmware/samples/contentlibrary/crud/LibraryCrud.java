package vmware.samples.contentlibrary.crud;

import com.vmware.content.LibraryModel;
import com.vmware.content.library.StorageBacking;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.apache.commons.cli.Option;
import vmware.samples.common.SamplesAbstractBase;
import vmware.samples.contentlibrary.client.ClsApiClient;
import vmware.samples.vcenter.helpers.DatastoreHelper;

public class LibraryCrud extends SamplesAbstractBase {
   private String dsName;
   private String libName = "demo-local-lib";
   private ClsApiClient client;
   private LibraryModel localLibrary;

   protected void parseArgs(String[] args) {
      Option dsNameOption = Option.builder().required(true).hasArg().argName("DATASTORE").longOpt("datastore").desc("The name of the VC datastore to be used for the local library.").build();
      Option libNameOption = Option.builder().longOpt("contentlibraryname").desc("OPTIONAL: The name of the local content library to be created.").required(false).hasArg().argName("CONTENT LIBRARY").build();
      List<Option> optionList = Arrays.asList(dsNameOption, libNameOption);
      super.parseArgs(optionList, args);
      this.dsName = (String)this.parsedOptions.get("datastore");
      String tmpLibName = (String)this.parsedOptions.get("contentlibraryname");
      this.libName = null != tmpLibName && !tmpLibName.isEmpty() ? tmpLibName : this.libName;
   }

   protected void setup() throws Exception {
      this.client = new ClsApiClient(this.vapiAuthHelper.getStubFactory(), this.sessionStubConfig);
   }

   protected void run() throws Exception {
      List<String> visibleCls = this.client.localLibraryService().list();
      System.out.println("All libraries : " + visibleCls);
      StorageBacking storageBacking = DatastoreHelper.createStorageBacking(this.vapiAuthHelper, this.sessionStubConfig, this.dsName);
      LibraryModel createSpec = new LibraryModel();
      createSpec.setName(this.libName);
      createSpec.setDescription("Local library backed by VC datastore");
      createSpec.setType(LibraryModel.LibraryType.LOCAL);
      createSpec.setStorageBackings(Collections.singletonList(storageBacking));
      String clientToken = UUID.randomUUID().toString();
      String libraryId = this.client.localLibraryService().create(clientToken, createSpec);
      System.out.println("Local library created : " + libraryId);
      this.localLibrary = this.client.localLibraryService().get(libraryId);
      System.out.println("Retrieved library : " + this.localLibrary);
      LibraryModel updateSpec = new LibraryModel();
      updateSpec.setDescription("new description");
      this.client.localLibraryService().update(libraryId, updateSpec);
      System.out.println("Updated library description");
   }

   protected void cleanup() throws Exception {
      if (this.localLibrary != null) {
         this.client.localLibraryService().delete(this.localLibrary.getId());
         System.out.println("Deleted Local Content Library : " + this.localLibrary.getId());
      }

   }

   public static void main(String[] args) throws Exception {
      (new LibraryCrud()).execute(args);
   }
}
