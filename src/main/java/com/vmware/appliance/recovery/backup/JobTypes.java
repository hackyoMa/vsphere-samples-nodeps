package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.ApiEnumeration;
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
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface JobTypes {
   public static final class BackupJobStatus implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private JobTypes.BackupRestoreProcessState state;
      private List<JobTypes.LocalizableMessage> messages;
      private long progress;
      private Calendar startTime;
      private Calendar endTime;
      protected final StructValue __dynamicStructureFields;

      public BackupJobStatus() {
         this(createEmptyStructValue());
      }

      protected BackupJobStatus(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public JobTypes.BackupRestoreProcessState getState() {
         return this.state;
      }

      public void setState(JobTypes.BackupRestoreProcessState state) {
         this.state = state;
      }

      public List<JobTypes.LocalizableMessage> getMessages() {
         return this.messages;
      }

      public void setMessages(List<JobTypes.LocalizableMessage> messages) {
         this.messages = messages;
      }

      public long getProgress() {
         return this.progress;
      }

      public void setProgress(long progress) {
         this.progress = progress;
      }

      public Calendar getStartTime() {
         return this.startTime;
      }

      public void setStartTime(Calendar startTime) {
         this.startTime = startTime;
      }

      public Calendar getEndTime() {
         return this.endTime;
      }

      public void setEndTime(Calendar endTime) {
         this.endTime = endTime;
      }

      public StructType _getType() {
         return JobDefinitions.backupJobStatus;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
         structValue.setField("messages", BindingsUtil.toDataValue(this.messages, this._getType().getField("messages")));
         structValue.setField("progress", BindingsUtil.toDataValue(this.progress, this._getType().getField("progress")));
         structValue.setField("start_time", BindingsUtil.toDataValue(this.startTime, this._getType().getField("start_time")));
         structValue.setField("end_time", BindingsUtil.toDataValue(this.endTime, this._getType().getField("end_time")));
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
         return JobDefinitions.backupJobStatus;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static JobTypes.BackupJobStatus _newInstance(StructValue structValue) {
         return new JobTypes.BackupJobStatus(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(JobDefinitions.backupJobStatus.getName());
      }

      public static final class Builder {
         private String id;
         private JobTypes.BackupRestoreProcessState state;
         private List<JobTypes.LocalizableMessage> messages;
         private long progress;
         private Calendar startTime;
         private Calendar endTime;

         public Builder(String id, JobTypes.BackupRestoreProcessState state, List<JobTypes.LocalizableMessage> messages, long progress, Calendar startTime) {
            this.id = id;
            this.state = state;
            this.messages = messages;
            this.progress = progress;
            this.startTime = startTime;
         }

         public JobTypes.BackupJobStatus.Builder setEndTime(Calendar endTime) {
            this.endTime = endTime;
            return this;
         }

         public JobTypes.BackupJobStatus build() {
            JobTypes.BackupJobStatus result = new JobTypes.BackupJobStatus();
            result.setId(this.id);
            result.setState(this.state);
            result.setMessages(this.messages);
            result.setProgress(this.progress);
            result.setStartTime(this.startTime);
            result.setEndTime(this.endTime);
            return result;
         }
      }
   }

   public static final class BackupRequest implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<String> parts;
      private char[] backupPassword;
      private JobTypes.LocationType locationType;
      private String location;
      private String locationUser;
      private char[] locationPassword;
      private String comment;
      protected final StructValue __dynamicStructureFields;

      public BackupRequest() {
         this(createEmptyStructValue());
      }

      protected BackupRequest(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public List<String> getParts() {
         return this.parts;
      }

      public void setParts(List<String> parts) {
         this.parts = parts;
      }

      public char[] getBackupPassword() {
         return this.backupPassword;
      }

      public void setBackupPassword(char[] backupPassword) {
         this.backupPassword = backupPassword;
      }

      public JobTypes.LocationType getLocationType() {
         return this.locationType;
      }

      public void setLocationType(JobTypes.LocationType locationType) {
         this.locationType = locationType;
      }

      public String getLocation() {
         return this.location;
      }

      public void setLocation(String location) {
         this.location = location;
      }

      public String getLocationUser() {
         return this.locationUser;
      }

      public void setLocationUser(String locationUser) {
         this.locationUser = locationUser;
      }

      public char[] getLocationPassword() {
         return this.locationPassword;
      }

      public void setLocationPassword(char[] locationPassword) {
         this.locationPassword = locationPassword;
      }

      public String getComment() {
         return this.comment;
      }

      public void setComment(String comment) {
         this.comment = comment;
      }

      public StructType _getType() {
         return JobDefinitions.backupRequest;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("parts", BindingsUtil.toDataValue(this.parts, this._getType().getField("parts")));
         structValue.setField("backup_password", BindingsUtil.toDataValue(this.backupPassword, this._getType().getField("backup_password")));
         structValue.setField("location_type", BindingsUtil.toDataValue(this.locationType, this._getType().getField("location_type")));
         structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
         structValue.setField("location_user", BindingsUtil.toDataValue(this.locationUser, this._getType().getField("location_user")));
         structValue.setField("location_password", BindingsUtil.toDataValue(this.locationPassword, this._getType().getField("location_password")));
         structValue.setField("comment", BindingsUtil.toDataValue(this.comment, this._getType().getField("comment")));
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
         return JobDefinitions.backupRequest;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static JobTypes.BackupRequest _newInstance(StructValue structValue) {
         return new JobTypes.BackupRequest(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(JobDefinitions.backupRequest.getName());
      }

      public static final class Builder {
         private List<String> parts;
         private char[] backupPassword;
         private JobTypes.LocationType locationType;
         private String location;
         private String locationUser;
         private char[] locationPassword;
         private String comment;

         public Builder(List<String> parts, JobTypes.LocationType locationType, String location) {
            this.parts = parts;
            this.locationType = locationType;
            this.location = location;
         }

         public JobTypes.BackupRequest.Builder setBackupPassword(char[] backupPassword) {
            this.backupPassword = backupPassword;
            return this;
         }

         public JobTypes.BackupRequest.Builder setLocationUser(String locationUser) {
            this.locationUser = locationUser;
            return this;
         }

         public JobTypes.BackupRequest.Builder setLocationPassword(char[] locationPassword) {
            this.locationPassword = locationPassword;
            return this;
         }

         public JobTypes.BackupRequest.Builder setComment(String comment) {
            this.comment = comment;
            return this;
         }

         public JobTypes.BackupRequest build() {
            JobTypes.BackupRequest result = new JobTypes.BackupRequest();
            result.setParts(this.parts);
            result.setBackupPassword(this.backupPassword);
            result.setLocationType(this.locationType);
            result.setLocation(this.location);
            result.setLocationUser(this.locationUser);
            result.setLocationPassword(this.locationPassword);
            result.setComment(this.comment);
            return result;
         }
      }
   }

   public static final class ReturnResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private JobTypes.ReturnStatus status;
      private List<JobTypes.LocalizableMessage> messages;
      protected final StructValue __dynamicStructureFields;

      public ReturnResult() {
         this(createEmptyStructValue());
      }

      protected ReturnResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public JobTypes.ReturnStatus getStatus() {
         return this.status;
      }

      public void setStatus(JobTypes.ReturnStatus status) {
         this.status = status;
      }

      public List<JobTypes.LocalizableMessage> getMessages() {
         return this.messages;
      }

      public void setMessages(List<JobTypes.LocalizableMessage> messages) {
         this.messages = messages;
      }

      public StructType _getType() {
         return JobDefinitions.returnResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("messages", BindingsUtil.toDataValue(this.messages, this._getType().getField("messages")));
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
         return JobDefinitions.returnResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static JobTypes.ReturnResult _newInstance(StructValue structValue) {
         return new JobTypes.ReturnResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(JobDefinitions.returnResult.getName());
      }

      public static final class Builder {
         private JobTypes.ReturnStatus status;
         private List<JobTypes.LocalizableMessage> messages;

         public Builder(JobTypes.ReturnStatus status, List<JobTypes.LocalizableMessage> messages) {
            this.status = status;
            this.messages = messages;
         }

         public JobTypes.ReturnResult build() {
            JobTypes.ReturnResult result = new JobTypes.ReturnResult();
            result.setStatus(this.status);
            result.setMessages(this.messages);
            return result;
         }
      }
   }

   public static final class LocalizableMessage implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private String defaultMessage;
      private List<String> args;
      protected final StructValue __dynamicStructureFields;

      public LocalizableMessage() {
         this(createEmptyStructValue());
      }

      protected LocalizableMessage(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public String getDefaultMessage() {
         return this.defaultMessage;
      }

      public void setDefaultMessage(String defaultMessage) {
         this.defaultMessage = defaultMessage;
      }

      public List<String> getArgs() {
         return this.args;
      }

      public void setArgs(List<String> args) {
         this.args = args;
      }

      public StructType _getType() {
         return JobDefinitions.localizableMessage;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("default_message", BindingsUtil.toDataValue(this.defaultMessage, this._getType().getField("default_message")));
         structValue.setField("args", BindingsUtil.toDataValue(this.args, this._getType().getField("args")));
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
         return JobDefinitions.localizableMessage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static JobTypes.LocalizableMessage _newInstance(StructValue structValue) {
         return new JobTypes.LocalizableMessage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(JobDefinitions.localizableMessage.getName());
      }

      public static final class Builder {
         private String id;
         private String defaultMessage;
         private List<String> args;

         public Builder(String id, String defaultMessage, List<String> args) {
            this.id = id;
            this.defaultMessage = defaultMessage;
            this.args = args;
         }

         public JobTypes.LocalizableMessage build() {
            JobTypes.LocalizableMessage result = new JobTypes.LocalizableMessage();
            result.setId(this.id);
            result.setDefaultMessage(this.defaultMessage);
            result.setArgs(this.args);
            return result;
         }
      }
   }

   public static final class BackupRestoreProcessState extends ApiEnumeration<JobTypes.BackupRestoreProcessState> {
      public static final JobTypes.BackupRestoreProcessState FAILED = new JobTypes.BackupRestoreProcessState("FAILED");
      public static final JobTypes.BackupRestoreProcessState INPROGRESS = new JobTypes.BackupRestoreProcessState("INPROGRESS");
      public static final JobTypes.BackupRestoreProcessState NONE = new JobTypes.BackupRestoreProcessState("NONE");
      public static final JobTypes.BackupRestoreProcessState SUCCEEDED = new JobTypes.BackupRestoreProcessState("SUCCEEDED");
      private static final long serialVersionUID = 1L;
      private static final JobTypes.BackupRestoreProcessState[] $VALUES;
      private static final Map<String, JobTypes.BackupRestoreProcessState> $NAME_TO_VALUE_MAP;

      private BackupRestoreProcessState() {
         super(JobTypes.BackupRestoreProcessState.Values._UNKNOWN.name());
      }

      private BackupRestoreProcessState(String name) {
         super(name);
      }

      public static JobTypes.BackupRestoreProcessState[] values() {
         return (JobTypes.BackupRestoreProcessState[])$VALUES.clone();
      }

      public static JobTypes.BackupRestoreProcessState valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            JobTypes.BackupRestoreProcessState predefined = (JobTypes.BackupRestoreProcessState)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new JobTypes.BackupRestoreProcessState(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == JobTypes.BackupRestoreProcessState.Values._UNKNOWN;
      }

      public JobTypes.BackupRestoreProcessState.Values getEnumValue() {
         try {
            return JobTypes.BackupRestoreProcessState.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return JobTypes.BackupRestoreProcessState.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new JobTypes.BackupRestoreProcessState[]{FAILED, INPROGRESS, NONE, SUCCEEDED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         FAILED,
         INPROGRESS,
         NONE,
         SUCCEEDED,
         _UNKNOWN;
      }
   }

   public static final class LocationType extends ApiEnumeration<JobTypes.LocationType> {
      public static final JobTypes.LocationType FTP = new JobTypes.LocationType("FTP");
      public static final JobTypes.LocationType HTTP = new JobTypes.LocationType("HTTP");
      public static final JobTypes.LocationType FTPS = new JobTypes.LocationType("FTPS");
      public static final JobTypes.LocationType HTTPS = new JobTypes.LocationType("HTTPS");
      public static final JobTypes.LocationType SCP = new JobTypes.LocationType("SCP");
      private static final long serialVersionUID = 1L;
      private static final JobTypes.LocationType[] $VALUES;
      private static final Map<String, JobTypes.LocationType> $NAME_TO_VALUE_MAP;

      private LocationType() {
         super(JobTypes.LocationType.Values._UNKNOWN.name());
      }

      private LocationType(String name) {
         super(name);
      }

      public static JobTypes.LocationType[] values() {
         return (JobTypes.LocationType[])$VALUES.clone();
      }

      public static JobTypes.LocationType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            JobTypes.LocationType predefined = (JobTypes.LocationType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new JobTypes.LocationType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == JobTypes.LocationType.Values._UNKNOWN;
      }

      public JobTypes.LocationType.Values getEnumValue() {
         try {
            return JobTypes.LocationType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return JobTypes.LocationType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new JobTypes.LocationType[]{FTP, HTTP, FTPS, HTTPS, SCP};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         FTP,
         HTTP,
         FTPS,
         HTTPS,
         SCP,
         _UNKNOWN;
      }
   }

   public static final class ReturnStatus extends ApiEnumeration<JobTypes.ReturnStatus> {
      public static final JobTypes.ReturnStatus FAIL = new JobTypes.ReturnStatus("FAIL");
      public static final JobTypes.ReturnStatus WARNING = new JobTypes.ReturnStatus("WARNING");
      public static final JobTypes.ReturnStatus OK = new JobTypes.ReturnStatus("OK");
      private static final long serialVersionUID = 1L;
      private static final JobTypes.ReturnStatus[] $VALUES;
      private static final Map<String, JobTypes.ReturnStatus> $NAME_TO_VALUE_MAP;

      private ReturnStatus() {
         super(JobTypes.ReturnStatus.Values._UNKNOWN.name());
      }

      private ReturnStatus(String name) {
         super(name);
      }

      public static JobTypes.ReturnStatus[] values() {
         return (JobTypes.ReturnStatus[])$VALUES.clone();
      }

      public static JobTypes.ReturnStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            JobTypes.ReturnStatus predefined = (JobTypes.ReturnStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new JobTypes.ReturnStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == JobTypes.ReturnStatus.Values._UNKNOWN;
      }

      public JobTypes.ReturnStatus.Values getEnumValue() {
         try {
            return JobTypes.ReturnStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return JobTypes.ReturnStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new JobTypes.ReturnStatus[]{FAIL, WARNING, OK};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         FAIL,
         WARNING,
         OK,
         _UNKNOWN;
      }
   }
}
