package com.vmware.vcenter.ovf.util;

import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vcenter.ovf.ExportFlagDefinitions;
import com.vmware.vcenter.ovf.ImportFlagDefinitions;
import com.vmware.vcenter.ovf.LibraryItemDefinitions;
import com.vmware.vcenter.ovf.StructDefinitions;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class StructTypeUtil {
   public static void populateCanonicalNameToStructTypeMap(Map<String, StructType> mapping) {
      Validate.notNull(mapping);
      add(mapping, "com.vmware.vcenter.ovf.certificate_params", StructDefinitions.certificateParams);
      add(mapping, "com.vmware.vcenter.ovf.deployment_option", StructDefinitions.deploymentOption);
      add(mapping, "com.vmware.vcenter.ovf.deployment_option_params", StructDefinitions.deploymentOptionParams);
      add(mapping, "com.vmware.vcenter.ovf.extra_config", StructDefinitions.extraConfig);
      add(mapping, "com.vmware.vcenter.ovf.extra_config_params", StructDefinitions.extraConfigParams);
      add(mapping, "com.vmware.vcenter.ovf.ip_allocation_params", StructDefinitions.ipAllocationParams);
      add(mapping, "com.vmware.vcenter.ovf.ovf_message", StructDefinitions.ovfMessage);
      add(mapping, "com.vmware.vcenter.ovf.parse_issue", StructDefinitions.parseIssue);
      add(mapping, "com.vmware.vcenter.ovf.ovf_error", StructDefinitions.ovfError);
      add(mapping, "com.vmware.vcenter.ovf.ovf_warning", StructDefinitions.ovfWarning);
      add(mapping, "com.vmware.vcenter.ovf.ovf_info", StructDefinitions.ovfInfo);
      add(mapping, "com.vmware.vcenter.ovf.ovf_params", StructDefinitions.ovfParams);
      add(mapping, "com.vmware.vcenter.ovf.property", StructDefinitions.property);
      add(mapping, "com.vmware.vcenter.ovf.property_params", StructDefinitions.propertyParams);
      add(mapping, "com.vmware.vcenter.ovf.scale_out_group", StructDefinitions.scaleOutGroup);
      add(mapping, "com.vmware.vcenter.ovf.scale_out_params", StructDefinitions.scaleOutParams);
      add(mapping, "com.vmware.vcenter.ovf.size_params", StructDefinitions.sizeParams);
      add(mapping, "com.vmware.vcenter.ovf.unknown_section", StructDefinitions.unknownSection);
      add(mapping, "com.vmware.vcenter.ovf.unknown_section_params", StructDefinitions.unknownSectionParams);
      add(mapping, "com.vmware.vcenter.ovf.vcenter_extension_params", StructDefinitions.vcenterExtensionParams);
      add(mapping, "com.vmware.vcenter.ovf.export_flag.info", ExportFlagDefinitions.info);
      add(mapping, "com.vmware.vcenter.ovf.import_flag.info", ImportFlagDefinitions.info);
      add(mapping, "com.vmware.vcenter.ovf.library_item.deployable_identity", LibraryItemDefinitions.deployableIdentity);
      add(mapping, "com.vmware.vcenter.ovf.library_item.resource_pool_deployment_spec", LibraryItemDefinitions.resourcePoolDeploymentSpec);
      add(mapping, "com.vmware.vcenter.ovf.library_item.storage_group_mapping", LibraryItemDefinitions.storageGroupMapping);
      add(mapping, "com.vmware.vcenter.ovf.library_item.result_info", LibraryItemDefinitions.resultInfo);
      add(mapping, "com.vmware.vcenter.ovf.library_item.deployment_result", LibraryItemDefinitions.deploymentResult);
      add(mapping, "com.vmware.vcenter.ovf.library_item.deployment_target", LibraryItemDefinitions.deploymentTarget);
      add(mapping, "com.vmware.vcenter.ovf.library_item.ovf_summary", LibraryItemDefinitions.ovfSummary);
      add(mapping, "com.vmware.vcenter.ovf.library_item.create_target", LibraryItemDefinitions.createTarget);
      add(mapping, "com.vmware.vcenter.ovf.library_item.create_spec", LibraryItemDefinitions.createSpec);
      add(mapping, "com.vmware.vcenter.ovf.library_item.create_result", LibraryItemDefinitions.createResult);
   }

   private static void add(Map<String, StructType> mapping, String key, StructType structType) {
      if (mapping.containsKey(key)) {
         throw new IllegalArgumentException("Two structures with the same canonical name detected: " + key + ". Unable to populate the map.");
      } else {
         mapping.put(key, structType);
      }
   }
}
