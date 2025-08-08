package com.vmware.appliance.recovery.reconciliation;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.ApiError;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.DynamicID;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface JobTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private LocalizableMessage description;
      private String service;
      private String operation;
      private String parent;
      private DynamicID target;
      private JobTypes.Status status;
      private Boolean cancelable;
      private ApiError error;
      private Calendar startTime;
      private Calendar endTime;
      private List<LocalizableMessage> messages;
      private long progress;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public LocalizableMessage getDescription() {
         return this.description;
      }

      public void setDescription(LocalizableMessage description) {
         this.description = description;
      }

      public String getService() {
         return this.service;
      }

      public void setService(String service) {
         this.service = service;
      }

      public String getOperation() {
         return this.operation;
      }

      public void setOperation(String operation) {
         this.operation = operation;
      }

      public String getParent() {
         return this.parent;
      }

      public void setParent(String parent) {
         this.parent = parent;
      }

      public DynamicID getTarget() {
         return this.target;
      }

      public void setTarget(DynamicID target) {
         this.target = target;
      }

      public JobTypes.Status getStatus() {
         return this.status;
      }

      public void setStatus(JobTypes.Status status) {
         this.status = status;
      }

      public Boolean getCancelable() {
         return this.cancelable;
      }

      public void setCancelable(Boolean cancelable) {
         this.cancelable = cancelable;
      }

      public ApiError getError() {
         return this.error;
      }

      public void setError(ApiError error) {
         this.error = error;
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

      public List<LocalizableMessage> getMessages() {
         return this.messages;
      }

      public void setMessages(List<LocalizableMessage> messages) {
         this.messages = messages;
      }

      public long getProgress() {
         return this.progress;
      }

      public void setProgress(long progress) {
         this.progress = progress;
      }

      public StructType _getType() {
         return JobDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("service", BindingsUtil.toDataValue(this.service, this._getType().getField("service")));
         structValue.setField("operation", BindingsUtil.toDataValue(this.operation, this._getType().getField("operation")));
         structValue.setField("parent", BindingsUtil.toDataValue(this.parent, this._getType().getField("parent")));
         structValue.setField("target", BindingsUtil.toDataValue(this.target, this._getType().getField("target")));
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("cancelable", BindingsUtil.toDataValue(this.cancelable, this._getType().getField("cancelable")));
         structValue.setField("error", BindingsUtil.toDataValue(this.error, this._getType().getField("error")));
         structValue.setField("start_time", BindingsUtil.toDataValue(this.startTime, this._getType().getField("start_time")));
         structValue.setField("end_time", BindingsUtil.toDataValue(this.endTime, this._getType().getField("end_time")));
         structValue.setField("messages", BindingsUtil.toDataValue(this.messages, this._getType().getField("messages")));
         structValue.setField("progress", BindingsUtil.toDataValue(this.progress, this._getType().getField("progress")));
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
         return JobDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static JobTypes.Info _newInstance(StructValue structValue) {
         return new JobTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(JobDefinitions.info.getName());
      }

      public static final class Builder {
         private LocalizableMessage description;
         private String service;
         private String operation;
         private String parent;
         private DynamicID target;
         private JobTypes.Status status;
         private Boolean cancelable;
         private ApiError error;
         private Calendar startTime;
         private Calendar endTime;
         private List<LocalizableMessage> messages;
         private long progress;

         public Builder(LocalizableMessage description, String service, String operation, JobTypes.Status status, List<LocalizableMessage> messages, long progress) {
            this.description = description;
            this.service = service;
            this.operation = operation;
            this.status = status;
            this.messages = messages;
            this.progress = progress;
         }

         public JobTypes.Info.Builder setParent(String parent) {
            this.parent = parent;
            return this;
         }

         public JobTypes.Info.Builder setTarget(DynamicID target) {
            this.target = target;
            return this;
         }

         public JobTypes.Info.Builder setCancelable(Boolean cancelable) {
            this.cancelable = cancelable;
            return this;
         }

         public JobTypes.Info.Builder setError(ApiError error) {
            this.error = error;
            return this;
         }

         public JobTypes.Info.Builder setStartTime(Calendar startTime) {
            this.startTime = startTime;
            return this;
         }

         public JobTypes.Info.Builder setEndTime(Calendar endTime) {
            this.endTime = endTime;
            return this;
         }

         public JobTypes.Info build() {
            JobTypes.Info result = new JobTypes.Info();
            result.setDescription(this.description);
            result.setService(this.service);
            result.setOperation(this.operation);
            result.setParent(this.parent);
            result.setTarget(this.target);
            result.setStatus(this.status);
            result.setCancelable(this.cancelable);
            result.setError(this.error);
            result.setStartTime(this.startTime);
            result.setEndTime(this.endTime);
            result.setMessages(this.messages);
            result.setProgress(this.progress);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String ssoAdminUserName;
      private char[] ssoAdminUserPassword;
      private Boolean ignoreWarnings;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getSsoAdminUserName() {
         return this.ssoAdminUserName;
      }

      public void setSsoAdminUserName(String ssoAdminUserName) {
         this.ssoAdminUserName = ssoAdminUserName;
      }

      public char[] getSsoAdminUserPassword() {
         return this.ssoAdminUserPassword;
      }

      public void setSsoAdminUserPassword(char[] ssoAdminUserPassword) {
         this.ssoAdminUserPassword = ssoAdminUserPassword;
      }

      public Boolean getIgnoreWarnings() {
         return this.ignoreWarnings;
      }

      public void setIgnoreWarnings(Boolean ignoreWarnings) {
         this.ignoreWarnings = ignoreWarnings;
      }

      public StructType _getType() {
         return JobDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("sso_admin_user_name", BindingsUtil.toDataValue(this.ssoAdminUserName, this._getType().getField("sso_admin_user_name")));
         structValue.setField("sso_admin_user_password", BindingsUtil.toDataValue(this.ssoAdminUserPassword, this._getType().getField("sso_admin_user_password")));
         structValue.setField("ignore_warnings", BindingsUtil.toDataValue(this.ignoreWarnings, this._getType().getField("ignore_warnings")));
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
         return JobDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static JobTypes.CreateSpec _newInstance(StructValue structValue) {
         return new JobTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(JobDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private String ssoAdminUserName;
         private char[] ssoAdminUserPassword;
         private Boolean ignoreWarnings;

         public JobTypes.CreateSpec.Builder setSsoAdminUserName(String ssoAdminUserName) {
            this.ssoAdminUserName = ssoAdminUserName;
            return this;
         }

         public JobTypes.CreateSpec.Builder setSsoAdminUserPassword(char[] ssoAdminUserPassword) {
            this.ssoAdminUserPassword = ssoAdminUserPassword;
            return this;
         }

         public JobTypes.CreateSpec.Builder setIgnoreWarnings(Boolean ignoreWarnings) {
            this.ignoreWarnings = ignoreWarnings;
            return this;
         }

         public JobTypes.CreateSpec build() {
            JobTypes.CreateSpec result = new JobTypes.CreateSpec();
            result.setSsoAdminUserName(this.ssoAdminUserName);
            result.setSsoAdminUserPassword(this.ssoAdminUserPassword);
            result.setIgnoreWarnings(this.ignoreWarnings);
            return result;
         }
      }
   }

   public static final class Status extends ApiEnumeration<JobTypes.Status> {
      public static final JobTypes.Status NONE = new JobTypes.Status("NONE");
      public static final JobTypes.Status RUNNING = new JobTypes.Status("RUNNING");
      public static final JobTypes.Status SUCCEEDED = new JobTypes.Status("SUCCEEDED");
      public static final JobTypes.Status FAILED = new JobTypes.Status("FAILED");
      private static final long serialVersionUID = 1L;
      private static final JobTypes.Status[] $VALUES;
      private static final Map<String, JobTypes.Status> $NAME_TO_VALUE_MAP;

      private Status() {
         super(JobTypes.Status.Values._UNKNOWN.name());
      }

      private Status(String name) {
         super(name);
      }

      public static JobTypes.Status[] values() {
         return (JobTypes.Status[])$VALUES.clone();
      }

      public static JobTypes.Status valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            JobTypes.Status predefined = (JobTypes.Status)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new JobTypes.Status(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == JobTypes.Status.Values._UNKNOWN;
      }

      public JobTypes.Status.Values getEnumValue() {
         try {
            return JobTypes.Status.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return JobTypes.Status.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new JobTypes.Status[]{NONE, RUNNING, SUCCEEDED, FAILED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         NONE,
         RUNNING,
         SUCCEEDED,
         FAILED,
         _UNKNOWN;
      }
   }
}
