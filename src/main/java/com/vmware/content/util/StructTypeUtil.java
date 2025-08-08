package com.vmware.content.util;

import com.vmware.content.LibraryDefinitions;
import com.vmware.content.SubscribedLibraryDefinitions;
import com.vmware.content.TypeDefinitions;
import com.vmware.content.library.ItemDefinitions;
import com.vmware.content.library.item.StorageDefinitions;
import com.vmware.content.library.item.StructDefinitions;
import com.vmware.content.library.item.downloadsession.FileDefinitions;
import com.vmware.vapi.bindings.type.StructType;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class StructTypeUtil {
   public static void populateCanonicalNameToStructTypeMap(Map<String, StructType> mapping) {
      Validate.notNull(mapping);
      add(mapping, "com.vmware.content.library.item.downloadsession.file.info", FileDefinitions.info);
      add(mapping, "com.vmware.content.library.item.download_session_model", StructDefinitions.downloadSessionModel);
      add(mapping, "com.vmware.content.library.item.transfer_endpoint", StructDefinitions.transferEndpoint);
      add(mapping, "com.vmware.content.library.item.update_session_model", StructDefinitions.updateSessionModel);
      add(mapping, "com.vmware.content.library.item.file.checksum_info", com.vmware.content.library.item.FileDefinitions.checksumInfo);
      add(mapping, "com.vmware.content.library.item.file.info", com.vmware.content.library.item.FileDefinitions.info);
      add(mapping, "com.vmware.content.library.item.storage.info", StorageDefinitions.info);
      add(mapping, "com.vmware.content.library.item.updatesession.file.add_spec", com.vmware.content.library.item.updatesession.FileDefinitions.addSpec);
      add(mapping, "com.vmware.content.library.item.updatesession.file.info", com.vmware.content.library.item.updatesession.FileDefinitions.info);
      add(mapping, "com.vmware.content.library.item.updatesession.file.validation_error", com.vmware.content.library.item.updatesession.FileDefinitions.validationError);
      add(mapping, "com.vmware.content.library.item.updatesession.file.validation_result", com.vmware.content.library.item.updatesession.FileDefinitions.validationResult);
      add(mapping, "com.vmware.content.library.item_model", com.vmware.content.library.StructDefinitions.itemModel);
      add(mapping, "com.vmware.content.library.optimization_info", com.vmware.content.library.StructDefinitions.optimizationInfo);
      add(mapping, "com.vmware.content.library.publish_info", com.vmware.content.library.StructDefinitions.publishInfo);
      add(mapping, "com.vmware.content.library.storage_backing", com.vmware.content.library.StructDefinitions.storageBacking);
      add(mapping, "com.vmware.content.library.subscription_info", com.vmware.content.library.StructDefinitions.subscriptionInfo);
      add(mapping, "com.vmware.content.library.item.find_spec", ItemDefinitions.findSpec);
      add(mapping, "com.vmware.content.configuration_model", com.vmware.content.StructDefinitions.configurationModel);
      add(mapping, "com.vmware.content.library_model", com.vmware.content.StructDefinitions.libraryModel);
      add(mapping, "com.vmware.content.library.find_spec", LibraryDefinitions.findSpec);
      add(mapping, "com.vmware.content.subscribed_library.probe_result", SubscribedLibraryDefinitions.probeResult);
      add(mapping, "com.vmware.content.type.info", TypeDefinitions.info);
   }

   private static void add(Map<String, StructType> mapping, String key, StructType structType) {
      if (mapping.containsKey(key)) {
         throw new IllegalArgumentException("Two structures with the same canonical name detected: " + key + ". Unable to populate the map.");
      } else {
         mapping.put(key, structType);
      }
   }
}
