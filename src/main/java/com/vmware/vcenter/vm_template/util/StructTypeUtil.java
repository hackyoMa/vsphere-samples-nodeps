package com.vmware.vcenter.vm_template.util;

import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vcenter.vm_template.LibraryItemsDefinitions;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class StructTypeUtil {
   public static void populateCanonicalNameToStructTypeMap(Map<String, StructType> mapping) {
      Validate.notNull(mapping);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.create_spec", LibraryItemsDefinitions.createSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.create_placement_spec", LibraryItemsDefinitions.createPlacementSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.create_spec_vm_home_storage_policy", LibraryItemsDefinitions.createSpecVmHomeStoragePolicy);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.create_spec_vm_home_storage", LibraryItemsDefinitions.createSpecVmHomeStorage);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.create_spec_disk_storage_policy", LibraryItemsDefinitions.createSpecDiskStoragePolicy);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.create_spec_disk_storage", LibraryItemsDefinitions.createSpecDiskStorage);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.deploy_spec", LibraryItemsDefinitions.deploySpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.hardware_customization_spec", LibraryItemsDefinitions.hardwareCustomizationSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.disk_update_spec", LibraryItemsDefinitions.diskUpdateSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.cpu_update_spec", LibraryItemsDefinitions.cpuUpdateSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.memory_update_spec", LibraryItemsDefinitions.memoryUpdateSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.ethernet_update_spec", LibraryItemsDefinitions.ethernetUpdateSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.deploy_placement_spec", LibraryItemsDefinitions.deployPlacementSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.deploy_spec_vm_home_storage_policy", LibraryItemsDefinitions.deploySpecVmHomeStoragePolicy);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.deploy_spec_vm_home_storage", LibraryItemsDefinitions.deploySpecVmHomeStorage);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.deploy_spec_disk_storage_policy", LibraryItemsDefinitions.deploySpecDiskStoragePolicy);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.deploy_spec_disk_storage", LibraryItemsDefinitions.deploySpecDiskStorage);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.guest_customization_spec", LibraryItemsDefinitions.guestCustomizationSpec);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.info", LibraryItemsDefinitions.info);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.cpu_info", LibraryItemsDefinitions.cpuInfo);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.memory_info", LibraryItemsDefinitions.memoryInfo);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.vm_home_storage_info", LibraryItemsDefinitions.vmHomeStorageInfo);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.disk_info", LibraryItemsDefinitions.diskInfo);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.disk_storage_info", LibraryItemsDefinitions.diskStorageInfo);
      add(mapping, "com.vmware.vcenter.vm_template.library_items.ethernet_info", LibraryItemsDefinitions.ethernetInfo);
   }

   private static void add(Map<String, StructType> mapping, String key, StructType structType) {
      if (mapping.containsKey(key)) {
         throw new IllegalArgumentException("Two structures with the same canonical name detected: " + key + ". Unable to populate the map.");
      } else {
         mapping.put(key, structType);
      }
   }
}
