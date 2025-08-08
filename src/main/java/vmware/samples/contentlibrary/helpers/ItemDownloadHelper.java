package vmware.samples.contentlibrary.helpers;

import com.vmware.content.library.Item;
import com.vmware.content.library.item.DownloadSession;
import com.vmware.content.library.item.DownloadSessionModel;
import com.vmware.content.library.item.downloadsession.File;
import com.vmware.content.library.item.downloadsession.FileTypes;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import vmware.samples.common.HttpClient;

public class ItemDownloadHelper {
   private static final long SESSION_FILE_TIMEOUT = 360L;

   public static void performDownload(DownloadSession downloadService, File downloadFileService, Item libItemService, String libraryItemId, java.io.File dir) {
      System.out.println("Download start for Library Item : " + libraryItemId + " Name : " + libItemService.get(libraryItemId).getName());
      String downloadSessionId = null;

      try {
         downloadSessionId = createDownloadSession(downloadService, libraryItemId, UUID.randomUUID().toString());
         downloadFiles(downloadService, downloadFileService, downloadSessionId, dir);
      } finally {
         downloadService.delete(downloadSessionId);
      }

   }

   private static void downloadFiles(DownloadSession downloadService, File downloadFileService, String sessionId, java.io.File dir) {
      HttpClient httpClient = new HttpClient(true);
      List<FileTypes.Info> downloadFileInfos = downloadFileService.list(sessionId);
      Iterator var6 = downloadFileInfos.iterator();

      while(var6.hasNext()) {
         FileTypes.Info downloadFileInfo = (FileTypes.Info)var6.next();
         prepareForDownload(downloadService, downloadFileService, sessionId, downloadFileInfo);
         downloadFileInfo = downloadFileService.get(sessionId, downloadFileInfo.getName());
         System.out.println("Download File Info : " + downloadFileInfo);

         try {
            URI downloadUri = downloadFileInfo.getDownloadEndpoint().getUri();
            String downloadUrl = downloadUri.toURL().toString();
            System.out.println("Download from URL : " + downloadUrl);
            InputStream inputStream = httpClient.downloadFile(downloadUrl);
            String fileName = downloadFileInfo.getName();
            downloadFile(inputStream, dir.getAbsolutePath() + System.getProperty("file.separator") + fileName);
         } catch (MalformedURLException var12) {
            System.out.println("Failed to download due to IOException!" + var12);
            throw new RuntimeException("Failed to download due to IOException!", var12);
         } catch (IOException var13) {
            System.out.println("IO exception during download" + var13);
            throw new RuntimeException("Failed to download due to IOException!", var13);
         }
      }

   }

   private static void prepareForDownload(DownloadSession downloadService, File downloadFileService, String sessionId, FileTypes.Info downloadFileInfo) {
      System.out.println("Download File name : " + downloadFileInfo.getName());
      System.out.println("Download File Prepare Status : " + downloadFileInfo.getStatus());
      downloadFileService.prepare(sessionId, downloadFileInfo.getName(), FileTypes.EndpointType.HTTPS);
      waitForDownloadFileReady(downloadService, downloadFileService, sessionId, downloadFileInfo.getName(), FileTypes.PrepareStatus.PREPARED, 360L);
   }

   private static void waitForDownloadFileReady(DownloadSession downloadService, File downloadFileService, String sessionId, String fileName, FileTypes.PrepareStatus expectedStatus, long timeOut) {
      Long endTime = System.currentTimeMillis() + timeOut * 1000L;

      try {
         Thread.sleep(5000L);
      } catch (InterruptedException var10) {
         var10.printStackTrace();
      }

      FileTypes.Info fileInfo = downloadFileService.get(sessionId, fileName);
      FileTypes.PrepareStatus currentStatus = fileInfo.getStatus();
      if (currentStatus != expectedStatus) {
         do {
            if (endTime <= System.currentTimeMillis()) {
               throw new RuntimeException("Timeout waiting for download file status to be PREPARED,  status : " + currentStatus.toString());
            }

            fileInfo = downloadFileService.get(sessionId, fileName);
            currentStatus = fileInfo.getStatus();
            System.out.println("Current Status : " + currentStatus);
            if (currentStatus == expectedStatus) {
               return;
            }
         } while(currentStatus != FileTypes.PrepareStatus.ERROR);

         System.out.println("DownloadSession Info : " + downloadService.get(sessionId));
         System.out.println("list on the downloadSessionFile : " + downloadFileService.list(sessionId));
         throw new RuntimeException("Error while waiting for download file status to be PREPARED...");
      }
   }

   private static String createDownloadSession(DownloadSession downloadService, String libraryItemId, String clientToken) {
      DownloadSessionModel downloadSpec = new DownloadSessionModel();
      downloadSpec.setLibraryItemId(libraryItemId);
      String sessionId = downloadService.create(clientToken, downloadSpec);
      return sessionId;
   }

   private static void downloadFile(InputStream inputStream, String fullPath) throws IOException {
      Files.copy(inputStream, Paths.get(fullPath), new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});
   }
}
