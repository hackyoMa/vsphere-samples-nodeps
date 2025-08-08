package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class Task implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String STATUS_STARTED = "STARTED";
   public static final String STATUS_CANCELING = "CANCELING";
   public static final String STATUS_FINISHED = "FINISHED";
   public static final String STATUS_FAILED = "FAILED";
   public static final String STATUS_CANCELED = "CANCELED";
   private Calendar updated;
   private String userId;
   private String updatedByUserId;
   private Calendar created;
   private long version;
   private String updatedByUserName;
   private String userName;
   private String id;
   private String status;
   private TaskRecordedFeatures recordedFeatures;
   private String resourceId;
   private String startTime;
   private List<ServiceError> serviceErrors;
   private Long retries;
   private String taskType;
   private List<TaskProgressPhase> taskProgressPhases;
   private String errorMessage;
   private String orgId;
   private Long progressPercent;
   private Long estimatedRemainingMinutes;
   private Structure params;
   private Calendar endTime;
   private String phaseInProgress;
   private String taskVersion;
   private String resourceType;
   private String subStatus;
   protected final StructValue __dynamicStructureFields;

   public Task() {
      this(createEmptyStructValue());
   }

   protected Task(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Calendar getUpdated() {
      return this.updated;
   }

   public void setUpdated(Calendar updated) {
      this.updated = updated;
   }

   public String getUserId() {
      return this.userId;
   }

   public void setUserId(String userId) {
      this.userId = userId;
   }

   public String getUpdatedByUserId() {
      return this.updatedByUserId;
   }

   public void setUpdatedByUserId(String updatedByUserId) {
      this.updatedByUserId = updatedByUserId;
   }

   public Calendar getCreated() {
      return this.created;
   }

   public void setCreated(Calendar created) {
      this.created = created;
   }

   public long getVersion() {
      return this.version;
   }

   public void setVersion(long version) {
      this.version = version;
   }

   public String getUpdatedByUserName() {
      return this.updatedByUserName;
   }

   public void setUpdatedByUserName(String updatedByUserName) {
      this.updatedByUserName = updatedByUserName;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String userName) {
      this.userName = userName;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String status) {
      this.status = status;
   }

   public TaskRecordedFeatures getRecordedFeatures() {
      return this.recordedFeatures;
   }

   public void setRecordedFeatures(TaskRecordedFeatures recordedFeatures) {
      this.recordedFeatures = recordedFeatures;
   }

   public String getResourceId() {
      return this.resourceId;
   }

   public void setResourceId(String resourceId) {
      this.resourceId = resourceId;
   }

   public String getStartTime() {
      return this.startTime;
   }

   public void setStartTime(String startTime) {
      this.startTime = startTime;
   }

   public List<ServiceError> getServiceErrors() {
      return this.serviceErrors;
   }

   public void setServiceErrors(List<ServiceError> serviceErrors) {
      this.serviceErrors = serviceErrors;
   }

   public Long getRetries() {
      return this.retries;
   }

   public void setRetries(Long retries) {
      this.retries = retries;
   }

   public String getTaskType() {
      return this.taskType;
   }

   public void setTaskType(String taskType) {
      this.taskType = taskType;
   }

   public List<TaskProgressPhase> getTaskProgressPhases() {
      return this.taskProgressPhases;
   }

   public void setTaskProgressPhases(List<TaskProgressPhase> taskProgressPhases) {
      this.taskProgressPhases = taskProgressPhases;
   }

   public String getErrorMessage() {
      return this.errorMessage;
   }

   public void setErrorMessage(String errorMessage) {
      this.errorMessage = errorMessage;
   }

   public String getOrgId() {
      return this.orgId;
   }

   public void setOrgId(String orgId) {
      this.orgId = orgId;
   }

   public Long getProgressPercent() {
      return this.progressPercent;
   }

   public void setProgressPercent(Long progressPercent) {
      this.progressPercent = progressPercent;
   }

   public Long getEstimatedRemainingMinutes() {
      return this.estimatedRemainingMinutes;
   }

   public void setEstimatedRemainingMinutes(Long estimatedRemainingMinutes) {
      this.estimatedRemainingMinutes = estimatedRemainingMinutes;
   }

   public Structure getParams() {
      return this.params;
   }

   public void setParams(Structure params) {
      this.params = params;
   }

   public Calendar getEndTime() {
      return this.endTime;
   }

   public void setEndTime(Calendar endTime) {
      this.endTime = endTime;
   }

   public String getPhaseInProgress() {
      return this.phaseInProgress;
   }

   public void setPhaseInProgress(String phaseInProgress) {
      this.phaseInProgress = phaseInProgress;
   }

   public String getTaskVersion() {
      return this.taskVersion;
   }

   public void setTaskVersion(String taskVersion) {
      this.taskVersion = taskVersion;
   }

   public String getResourceType() {
      return this.resourceType;
   }

   public void setResourceType(String resourceType) {
      this.resourceType = resourceType;
   }

   public String getSubStatus() {
      return this.subStatus;
   }

   public void setSubStatus(String subStatus) {
      this.subStatus = subStatus;
   }

   public StructType _getType() {
      return StructDefinitions.task;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("updated", BindingsUtil.toDataValue(this.updated, this._getType().getField("updated")));
      structValue.setField("user_id", BindingsUtil.toDataValue(this.userId, this._getType().getField("user_id")));
      structValue.setField("updated_by_user_id", BindingsUtil.toDataValue(this.updatedByUserId, this._getType().getField("updated_by_user_id")));
      structValue.setField("created", BindingsUtil.toDataValue(this.created, this._getType().getField("created")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("updated_by_user_name", BindingsUtil.toDataValue(this.updatedByUserName, this._getType().getField("updated_by_user_name")));
      structValue.setField("user_name", BindingsUtil.toDataValue(this.userName, this._getType().getField("user_name")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
      structValue.setField("recorded_features", BindingsUtil.toDataValue(this.recordedFeatures, this._getType().getField("recorded_features")));
      structValue.setField("resource_id", BindingsUtil.toDataValue(this.resourceId, this._getType().getField("resource_id")));
      structValue.setField("start_time", BindingsUtil.toDataValue(this.startTime, this._getType().getField("start_time")));
      structValue.setField("service_errors", BindingsUtil.toDataValue(this.serviceErrors, this._getType().getField("service_errors")));
      structValue.setField("retries", BindingsUtil.toDataValue(this.retries, this._getType().getField("retries")));
      structValue.setField("task_type", BindingsUtil.toDataValue(this.taskType, this._getType().getField("task_type")));
      structValue.setField("task_progress_phases", BindingsUtil.toDataValue(this.taskProgressPhases, this._getType().getField("task_progress_phases")));
      structValue.setField("error_message", BindingsUtil.toDataValue(this.errorMessage, this._getType().getField("error_message")));
      structValue.setField("org_id", BindingsUtil.toDataValue(this.orgId, this._getType().getField("org_id")));
      structValue.setField("progress_percent", BindingsUtil.toDataValue(this.progressPercent, this._getType().getField("progress_percent")));
      structValue.setField("estimated_remaining_minutes", BindingsUtil.toDataValue(this.estimatedRemainingMinutes, this._getType().getField("estimated_remaining_minutes")));
      structValue.setField("params", BindingsUtil.toDataValue(this.params, this._getType().getField("params")));
      structValue.setField("end_time", BindingsUtil.toDataValue(this.endTime, this._getType().getField("end_time")));
      structValue.setField("phase_in_progress", BindingsUtil.toDataValue(this.phaseInProgress, this._getType().getField("phase_in_progress")));
      structValue.setField("task_version", BindingsUtil.toDataValue(this.taskVersion, this._getType().getField("task_version")));
      structValue.setField("resource_type", BindingsUtil.toDataValue(this.resourceType, this._getType().getField("resource_type")));
      structValue.setField("sub_status", BindingsUtil.toDataValue(this.subStatus, this._getType().getField("sub_status")));
   }

   public void _validate() {
      this._getType().validate(this._getDataValue());
   }

   public boolean equals(Object obj) {
      return BindingsUtil.areEqual(this, obj);
   }

   public int hashCode() {
      return BindingsUtil.computeHashCode(this);
   }

   public String toString() {
      return BindingsUtil.convertToString(this, this.__dynamicStructureFields);
   }

   public boolean _hasTypeNameOf(Class<? extends Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
   }

   public <T extends Structure> T _convertTo(Class<T> clazz) {
      return BindingsUtil.convertTo(this, clazz);
   }

   public void _setDynamicField(String fieldName, DataValue fieldValue) {
      if (this._getType().getFieldNames().contains(fieldName)) {
         throw new BindingsException("The structure contains static field with name " + fieldName);
      } else {
         this.__dynamicStructureFields.setField(fieldName, fieldValue);
      }
   }

   public DataValue _getDynamicField(String fieldName) {
      if (!this.__dynamicStructureFields.getFieldNames().contains(fieldName)) {
         throw new BindingsException("The structure doesn't contain dynamic field with name " + fieldName);
      } else {
         return this.__dynamicStructureFields.getField(fieldName);
      }
   }

   public Set<String> _getDynamicFieldNames() {
      return this.__dynamicStructureFields.getFieldNames();
   }

   public static StructType _getClassType() {
      return StructDefinitions.task;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Task _newInstance(StructValue structValue) {
      return new Task(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.task.getName());
   }

   public static final class Builder {
      private Calendar updated;
      private String userId;
      private String updatedByUserId;
      private Calendar created;
      private long version;
      private String updatedByUserName;
      private String userName;
      private String id;
      private String status;
      private TaskRecordedFeatures recordedFeatures;
      private String resourceId;
      private String startTime;
      private List<ServiceError> serviceErrors;
      private Long retries;
      private String taskType;
      private List<TaskProgressPhase> taskProgressPhases;
      private String errorMessage;
      private String orgId;
      private Long progressPercent;
      private Long estimatedRemainingMinutes;
      private Structure params;
      private Calendar endTime;
      private String phaseInProgress;
      private String taskVersion;
      private String resourceType;
      private String subStatus;

      public Builder(Calendar updated, String userId, String updatedByUserId, Calendar created, long version, String userName, String id) {
         this.updated = updated;
         this.userId = userId;
         this.updatedByUserId = updatedByUserId;
         this.created = created;
         this.version = version;
         this.userName = userName;
         this.id = id;
      }

      public Task.Builder setUpdatedByUserName(String updatedByUserName) {
         this.updatedByUserName = updatedByUserName;
         return this;
      }

      public Task.Builder setStatus(String status) {
         this.status = status;
         return this;
      }

      public Task.Builder setRecordedFeatures(TaskRecordedFeatures recordedFeatures) {
         this.recordedFeatures = recordedFeatures;
         return this;
      }

      public Task.Builder setResourceId(String resourceId) {
         this.resourceId = resourceId;
         return this;
      }

      public Task.Builder setStartTime(String startTime) {
         this.startTime = startTime;
         return this;
      }

      public Task.Builder setServiceErrors(List<ServiceError> serviceErrors) {
         this.serviceErrors = serviceErrors;
         return this;
      }

      public Task.Builder setRetries(Long retries) {
         this.retries = retries;
         return this;
      }

      public Task.Builder setTaskType(String taskType) {
         this.taskType = taskType;
         return this;
      }

      public Task.Builder setTaskProgressPhases(List<TaskProgressPhase> taskProgressPhases) {
         this.taskProgressPhases = taskProgressPhases;
         return this;
      }

      public Task.Builder setErrorMessage(String errorMessage) {
         this.errorMessage = errorMessage;
         return this;
      }

      public Task.Builder setOrgId(String orgId) {
         this.orgId = orgId;
         return this;
      }

      public Task.Builder setProgressPercent(Long progressPercent) {
         this.progressPercent = progressPercent;
         return this;
      }

      public Task.Builder setEstimatedRemainingMinutes(Long estimatedRemainingMinutes) {
         this.estimatedRemainingMinutes = estimatedRemainingMinutes;
         return this;
      }

      public Task.Builder setParams(Structure params) {
         this.params = params;
         return this;
      }

      public Task.Builder setEndTime(Calendar endTime) {
         this.endTime = endTime;
         return this;
      }

      public Task.Builder setPhaseInProgress(String phaseInProgress) {
         this.phaseInProgress = phaseInProgress;
         return this;
      }

      public Task.Builder setTaskVersion(String taskVersion) {
         this.taskVersion = taskVersion;
         return this;
      }

      public Task.Builder setResourceType(String resourceType) {
         this.resourceType = resourceType;
         return this;
      }

      public Task.Builder setSubStatus(String subStatus) {
         this.subStatus = subStatus;
         return this;
      }

      public Task build() {
         Task result = new Task();
         result.setUpdated(this.updated);
         result.setUserId(this.userId);
         result.setUpdatedByUserId(this.updatedByUserId);
         result.setCreated(this.created);
         result.setVersion(this.version);
         result.setUpdatedByUserName(this.updatedByUserName);
         result.setUserName(this.userName);
         result.setId(this.id);
         result.setStatus(this.status);
         result.setRecordedFeatures(this.recordedFeatures);
         result.setResourceId(this.resourceId);
         result.setStartTime(this.startTime);
         result.setServiceErrors(this.serviceErrors);
         result.setRetries(this.retries);
         result.setTaskType(this.taskType);
         result.setTaskProgressPhases(this.taskProgressPhases);
         result.setErrorMessage(this.errorMessage);
         result.setOrgId(this.orgId);
         result.setProgressPercent(this.progressPercent);
         result.setEstimatedRemainingMinutes(this.estimatedRemainingMinutes);
         result.setParams(this.params);
         result.setEndTime(this.endTime);
         result.setPhaseInProgress(this.phaseInProgress);
         result.setTaskVersion(this.taskVersion);
         result.setResourceType(this.resourceType);
         result.setSubStatus(this.subStatus);
         return result;
      }
   }
}
