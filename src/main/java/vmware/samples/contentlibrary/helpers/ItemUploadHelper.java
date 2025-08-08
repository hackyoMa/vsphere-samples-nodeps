package vmware.samples.contentlibrary.helpers;

import com.vmware.content.library.Item;
import com.vmware.content.library.item.UpdateSession;
import com.vmware.content.library.item.UpdateSessionModel;
import com.vmware.content.library.item.updatesession.File;
import com.vmware.content.library.item.updatesession.FileTypes;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import vmware.samples.common.HttpClient;

public class ItemUploadHelper {
   public static void performUpload(UpdateSession uploadService, File uploadFileService, Item libItemService, String libItemId, List<String> fileLocations) {
      List<String> fileNames = new ArrayList();
      Iterator var6 = fileLocations.iterator();

      while(var6.hasNext()) {
         String location = (String)var6.next();
         java.io.File file = new java.io.File(location);
         fileNames.add(file.getName());
      }

      String sessionId = createUploadSession(uploadService, libItemService, libItemId);
      uploadFiles(uploadFileService, sessionId, fileNames, fileLocations);
      List<FileTypes.ValidationError> invalidFiles = uploadFileService.validate(sessionId).getInvalidFiles();
      Set<String> missingFiles = uploadFileService.validate(sessionId).getMissingFiles();
      System.out.println("UploadSession Info : " + uploadService.get(sessionId));
      System.out.println("Invalid Files : " + invalidFiles);
      System.out.println("Missing Files : " + missingFiles);
      if (missingFiles.size() == 0 && invalidFiles.size() == 0) {
         uploadService.complete(sessionId);
         uploadService.delete(sessionId);
      }

      if (invalidFiles.size() != 0) {
         uploadService.fail(sessionId, ((FileTypes.ValidationError)invalidFiles.get(0)).getErrorMessage().toString());
         uploadService.delete(sessionId);
         System.out.println("Invalid files : " + invalidFiles);
         throw new RuntimeException(invalidFiles.toString());
      } else if (missingFiles.size() != 0) {
         uploadService.cancel(sessionId);
         System.out.println("Following files are missing : " + missingFiles);
         throw new RuntimeException("Missing the required files : " + missingFiles);
      } else {
         System.out.println("The Library Item version after the upload commit : " + libItemService.get(libItemId).getContentVersion());
      }
   }

   private static String createUploadSession(UpdateSession uploadService, Item libItemService, String libraryItemId) {
      String currentVersion = libItemService.get(libraryItemId).getContentVersion();
      UpdateSessionModel createSpec = new UpdateSessionModel();
      createSpec.setLibraryItemId(libraryItemId);
      createSpec.setLibraryItemContentVersion(currentVersion);
      String sessionId = uploadService.create(UUID.randomUUID().toString(), createSpec);
      return sessionId;
   }

   private static void uploadFiles(File uploadFileService, String sessionId, List<String> fileNames, List<String> fileLocations) {
      assert fileNames.size() == fileLocations.size();

      for(int i = 0; i < fileNames.size(); ++i) {
         uploadFile(uploadFileService, sessionId, (String)fileNames.get(i), (String)fileLocations.get(i));
      }

   }

   public static FileTypes.Info uploadFile(File uploadFileService, String sessionId, String fileName, String fileLocation) {
      HttpClient httpClient = new HttpClient(true);
      FileTypes.AddSpec addSpec = new FileTypes.AddSpec();
      addSpec.setName(fileName);
      addSpec.setSourceType(FileTypes.SourceType.PUSH);
      uploadFileService.add(sessionId, addSpec);
      FileTypes.Info fileInfo = uploadFileService.get(sessionId, fileName);
      URI transferUri = fileInfo.getUploadEndpoint().getUri();
      System.out.println("File Location : " + fileLocation);
      java.io.File file1 = new java.io.File(fileLocation);
      System.out.println("File Name " + file1.getName());

      try {
         String transferUrl = transferUri.toURL().toString();
         System.out.println("Upload/Transfer URL : " + transferUrl);
         httpClient.upload(file1, transferUrl);
      } catch (MalformedURLException var10) {
         throw new RuntimeException("Failed to upload due to IOException!", var10);
      }

      fileInfo = uploadFileService.get(sessionId, fileName);
      return fileInfo;
   }

   public static java.io.File createTempDir(String prefix) throws IOException {
      java.io.File temp = java.io.File.createTempFile(prefix, "");
      temp.delete();
      temp.mkdir();
      temp.deleteOnExit();
      return temp;
   }

   public static String copyResourceToFile(String resourceName, java.io.File dir, String filename) throws IOException {
      java.io.File tempFile = new java.io.File(dir, filename);
      tempFile.deleteOnExit();
      ClassLoader classLoader = ItemUploadHelper.class.getClassLoader();
      InputStream in = classLoader.getResourceAsStream(resourceName);
      Throwable var6 = null;

      try {
         OutputStream out = new FileOutputStream(tempFile);
         Throwable var8 = null;

         try {
            byte[] buffer = new byte[4096];

            int n;
            while((n = in.read(buffer)) > 0) {
               out.write(buffer, 0, n);
            }
         } catch (Throwable var32) {
            var8 = var32;
            throw var32;
         } finally {
            if (out != null) {
               if (var8 != null) {
                  try {
                     out.close();
                  } catch (Throwable var31) {
                     var8.addSuppressed(var31);
                  }
               } else {
                  out.close();
               }
            }

         }
      } catch (Throwable var34) {
         var6 = var34;
         throw var34;
      } finally {
         if (in != null) {
            if (var6 != null) {
               try {
                  in.close();
               } catch (Throwable var30) {
                  var6.addSuppressed(var30);
               }
            } else {
               in.close();
            }
         }

      }

      return tempFile.getAbsolutePath();
   }
}
