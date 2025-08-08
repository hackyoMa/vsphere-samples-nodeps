package vmware.samples.contentlibrary.delete;

import com.vmware.content.LibraryModel;
import com.vmware.content.LibraryTypes;
import com.vmware.content.library.StorageBacking;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.cli.Option;
import org.apache.commons.lang.StringUtils;
import vmware.samples.common.SamplesAbstractBase;
import vmware.samples.contentlibrary.client.ClsApiClient;
import vmware.samples.vcenter.helpers.DatastoreHelper;

public class ContentLibraryDelete extends SamplesAbstractBase {
   private String dsName;
   private String libName;
   private ClsApiClient client;
   private StorageBacking sbacking;

   protected void parseArgs(String[] args) {
      Option libNameOption = Option.builder().required(false).hasArg().argName("CONTENT LIBRARY").longOpt("contentlibraryname").desc("OPTIONAL: If provided Content Library with this name will be deleted.").build();
      Option dsNameOption = Option.builder().required(true).hasArg().argName("DATASTORE").longOpt("datastore").desc("REQUIRED: Content Librarie(s) under this VC datastore will be deleted.").build();
      List<Option> optionList = Arrays.asList(dsNameOption, libNameOption);
      super.parseArgs(optionList, args);
      this.dsName = (String)this.parsedOptions.get("datastore");
      this.libName = (String)this.parsedOptions.get("contentlibraryname");
   }

   protected void setup() throws Exception {
      this.client = new ClsApiClient(this.vapiAuthHelper.getStubFactory(), this.sessionStubConfig);
      this.sbacking = DatastoreHelper.createStorageBacking(this.vapiAuthHelper, this.sessionStubConfig, this.dsName);
   }

   protected void run() throws Exception {
      String libraryId;
      if (!StringUtils.isBlank(this.libName)) {
         LibraryTypes.FindSpec findSpec = new LibraryTypes.FindSpec();
         findSpec.setName(this.libName);
         List<String> libraryIds = this.client.libraryService().find(findSpec);

         assert !libraryIds.isEmpty() : "Unable to find a library with name: " + this.libName;

         libraryId = (String)libraryIds.get(0);
         System.out.println("Found library : " + libraryId);
         this.deleteContentLibrary(libraryId);
      } else {
         List<String> visibleCls = this.client.localLibraryService().list();
         System.out.println("All libraries : " + visibleCls);
         Iterator var5 = visibleCls.iterator();

         while(var5.hasNext()) {
            libraryId = (String)var5.next();
            this.deleteContentLibrary(libraryId);
         }
      }

   }

   private void deleteContentLibrary(String libraryId) {
      boolean canDelete = false;
      LibraryModel localLibrary = this.client.localLibraryService().get(libraryId);
      Iterator iterator = localLibrary.getStorageBackings().iterator();

      while(iterator.hasNext()) {
         StorageBacking sbackingtmp = (StorageBacking)iterator.next();
         if (this.sbacking.equals(sbackingtmp)) {
            canDelete = true;
            break;
         }
      }

      if (canDelete) {
         this.client.localLibraryService().delete(libraryId);
         System.out.println("Deleted Content Library : " + libraryId);
      } else {
         System.out.println("Can not delete Content Library : " + libraryId);
      }

   }

   protected void cleanup() throws Exception {
   }

   public static void main(String[] args) throws Exception {
      (new ContentLibraryDelete()).execute(args);
   }
}
