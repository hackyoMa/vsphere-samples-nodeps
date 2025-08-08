package com.vmware.appliance.recovery.util;

import com.vmware.appliance.recovery.BackupDefinitions;
import com.vmware.appliance.recovery.RestoreDefinitions;
import com.vmware.appliance.recovery.backup.JobDefinitions;
import com.vmware.appliance.recovery.backup.PartsDefinitions;
import com.vmware.appliance.recovery.backup.SchedulesDefinitions;
import com.vmware.appliance.recovery.backup.StructDefinitions;
import com.vmware.appliance.recovery.backup.job.DetailsDefinitions;
import com.vmware.appliance.recovery.backup.system_name.ArchiveDefinitions;
import com.vmware.vapi.bindings.type.StructType;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class StructTypeUtil {
   public static void populateCanonicalNameToStructTypeMap(Map<String, StructType> mapping) {
      Validate.notNull(mapping);
      add(mapping, "com.vmware.appliance.recovery.backup.localizable_message", BackupDefinitions.localizableMessage);
      add(mapping, "com.vmware.appliance.recovery.backup.return_result", BackupDefinitions.returnResult);
      add(mapping, "com.vmware.appliance.recovery.backup.backup_request", BackupDefinitions.backupRequest);
      add(mapping, "com.vmware.appliance.recovery.restore.restore_request", RestoreDefinitions.restoreRequest);
      add(mapping, "com.vmware.appliance.recovery.restore.localizable_message", RestoreDefinitions.localizableMessage);
      add(mapping, "com.vmware.appliance.recovery.restore.metadata", RestoreDefinitions.metadata);
      add(mapping, "com.vmware.appliance.recovery.backup.job.details.info", DetailsDefinitions.info);
      add(mapping, "com.vmware.appliance.recovery.backup.job.details.filter_spec", DetailsDefinitions.filterSpec);
      add(mapping, "com.vmware.appliance.recovery.backup.location_spec", StructDefinitions.locationSpec);
      add(mapping, "com.vmware.appliance.recovery.backup.job.localizable_message", JobDefinitions.localizableMessage);
      add(mapping, "com.vmware.appliance.recovery.backup.job.return_result", JobDefinitions.returnResult);
      add(mapping, "com.vmware.appliance.recovery.backup.job.backup_request", JobDefinitions.backupRequest);
      add(mapping, "com.vmware.appliance.recovery.backup.job.backup_job_status", JobDefinitions.backupJobStatus);
      add(mapping, "com.vmware.appliance.recovery.backup.parts.localizable_message", PartsDefinitions.localizableMessage);
      add(mapping, "com.vmware.appliance.recovery.backup.parts.part", PartsDefinitions.part);
      add(mapping, "com.vmware.appliance.recovery.backup.schedules.retention_info", SchedulesDefinitions.retentionInfo);
      add(mapping, "com.vmware.appliance.recovery.backup.schedules.recurrence_info", SchedulesDefinitions.recurrenceInfo);
      add(mapping, "com.vmware.appliance.recovery.backup.schedules.create_spec", SchedulesDefinitions.createSpec);
      add(mapping, "com.vmware.appliance.recovery.backup.schedules.info", SchedulesDefinitions.info);
      add(mapping, "com.vmware.appliance.recovery.backup.schedules.update_spec", SchedulesDefinitions.updateSpec);
      add(mapping, "com.vmware.appliance.recovery.backup.system_name.archive.info", ArchiveDefinitions.info);
      add(mapping, "com.vmware.appliance.recovery.backup.system_name.archive.summary", ArchiveDefinitions.summary);
      add(mapping, "com.vmware.appliance.recovery.backup.system_name.archive.filter_spec", ArchiveDefinitions.filterSpec);
      add(mapping, "com.vmware.appliance.recovery.reconciliation.job.create_spec", com.vmware.appliance.recovery.reconciliation.JobDefinitions.createSpec);
      add(mapping, "com.vmware.appliance.recovery.reconciliation.job.info", com.vmware.appliance.recovery.reconciliation.JobDefinitions.info);
      add(mapping, "com.vmware.appliance.recovery.restore.job.localizable_message", com.vmware.appliance.recovery.restore.JobDefinitions.localizableMessage);
      add(mapping, "com.vmware.appliance.recovery.restore.job.return_result", com.vmware.appliance.recovery.restore.JobDefinitions.returnResult);
      add(mapping, "com.vmware.appliance.recovery.restore.job.restore_request", com.vmware.appliance.recovery.restore.JobDefinitions.restoreRequest);
      add(mapping, "com.vmware.appliance.recovery.restore.job.restore_job_status", com.vmware.appliance.recovery.restore.JobDefinitions.restoreJobStatus);
   }

   private static void add(Map<String, StructType> mapping, String key, StructType structType) {
      if (mapping.containsKey(key)) {
         throw new IllegalArgumentException("Two structures with the same canonical name detected: " + key + ". Unable to populate the map.");
      } else {
         mapping.put(key, structType);
      }
   }
}
