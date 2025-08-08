package com.vmware.appliance.recovery.backup.job;

import com.vmware.cis.task.Progress;
import com.vmware.cis.task.Status;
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
import java.net.URI;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface DetailsTypes {
   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> jobs;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getJobs() {
         return this.jobs;
      }

      public void setJobs(Set<String> jobs) {
         this.jobs = jobs;
      }

      public StructType _getType() {
         return DetailsDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("jobs", BindingsUtil.toDataValue(this.jobs, this._getType().getField("jobs")));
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
         return DetailsDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DetailsTypes.FilterSpec _newInstance(StructValue structValue) {
         return new DetailsTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DetailsDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> jobs;

         public DetailsTypes.FilterSpec.Builder setJobs(Set<String> jobs) {
            this.jobs = jobs;
            return this;
         }

         public DetailsTypes.FilterSpec build() {
            DetailsTypes.FilterSpec result = new DetailsTypes.FilterSpec();
            result.setJobs(this.jobs);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private URI location;
      private Long duration;
      private Long size;
      private Progress progress;
      private String locationUser;
      private DetailsTypes.Type type;
      private List<LocalizableMessage> messages;
      private LocalizableMessage description;
      private String service;
      private String operation;
      private String parent;
      private DynamicID target;
      private Status status;
      private boolean cancelable;
      private ApiError error;
      private Calendar startTime;
      private Calendar endTime;
      private String user;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public URI getLocation() {
         return this.location;
      }

      public void setLocation(URI location) {
         this.location = location;
      }

      public Long getDuration() {
         return this.duration;
      }

      public void setDuration(Long duration) {
         this.duration = duration;
      }

      public Long getSize() {
         return this.size;
      }

      public void setSize(Long size) {
         this.size = size;
      }

      public Progress getProgress() {
         return this.progress;
      }

      public void setProgress(Progress progress) {
         this.progress = progress;
      }

      public String getLocationUser() {
         return this.locationUser;
      }

      public void setLocationUser(String locationUser) {
         this.locationUser = locationUser;
      }

      public DetailsTypes.Type getType() {
         return this.type;
      }

      public void setType(DetailsTypes.Type type) {
         this.type = type;
      }

      public List<LocalizableMessage> getMessages() {
         return this.messages;
      }

      public void setMessages(List<LocalizableMessage> messages) {
         this.messages = messages;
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

      public Status getStatus() {
         return this.status;
      }

      public void setStatus(Status status) {
         this.status = status;
      }

      public boolean getCancelable() {
         return this.cancelable;
      }

      public void setCancelable(boolean cancelable) {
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

      public String getUser() {
         return this.user;
      }

      public void setUser(String user) {
         this.user = user;
      }

      public StructType _getType() {
         return DetailsDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("location", BindingsUtil.toDataValue(this.location, this._getType().getField("location")));
         structValue.setField("duration", BindingsUtil.toDataValue(this.duration, this._getType().getField("duration")));
         structValue.setField("size", BindingsUtil.toDataValue(this.size, this._getType().getField("size")));
         structValue.setField("progress", BindingsUtil.toDataValue(this.progress, this._getType().getField("progress")));
         structValue.setField("location_user", BindingsUtil.toDataValue(this.locationUser, this._getType().getField("location_user")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("messages", BindingsUtil.toDataValue(this.messages, this._getType().getField("messages")));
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
         structValue.setField("user", BindingsUtil.toDataValue(this.user, this._getType().getField("user")));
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
         return DetailsDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static DetailsTypes.Info _newInstance(StructValue structValue) {
         return new DetailsTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(DetailsDefinitions.info.getName());
      }

      public static final class Builder {
         private URI location;
         private Long duration;
         private Long size;
         private Progress progress;
         private String locationUser;
         private DetailsTypes.Type type;
         private List<LocalizableMessage> messages;
         private LocalizableMessage description;
         private String service;
         private String operation;
         private String parent;
         private DynamicID target;
         private Status status;
         private boolean cancelable;
         private ApiError error;
         private Calendar startTime;
         private Calendar endTime;
         private String user;

         public Builder(URI location, String locationUser, DetailsTypes.Type type, List<LocalizableMessage> messages, LocalizableMessage description, String service, String operation, Status status, boolean cancelable) {
            this.location = location;
            this.locationUser = locationUser;
            this.type = type;
            this.messages = messages;
            this.description = description;
            this.service = service;
            this.operation = operation;
            this.status = status;
            this.cancelable = cancelable;
         }

         public DetailsTypes.Info.Builder setDuration(Long duration) {
            this.duration = duration;
            return this;
         }

         public DetailsTypes.Info.Builder setSize(Long size) {
            this.size = size;
            return this;
         }

         public DetailsTypes.Info.Builder setProgress(Progress progress) {
            this.progress = progress;
            return this;
         }

         public DetailsTypes.Info.Builder setParent(String parent) {
            this.parent = parent;
            return this;
         }

         public DetailsTypes.Info.Builder setTarget(DynamicID target) {
            this.target = target;
            return this;
         }

         public DetailsTypes.Info.Builder setError(ApiError error) {
            this.error = error;
            return this;
         }

         public DetailsTypes.Info.Builder setStartTime(Calendar startTime) {
            this.startTime = startTime;
            return this;
         }

         public DetailsTypes.Info.Builder setEndTime(Calendar endTime) {
            this.endTime = endTime;
            return this;
         }

         public DetailsTypes.Info.Builder setUser(String user) {
            this.user = user;
            return this;
         }

         public DetailsTypes.Info build() {
            DetailsTypes.Info result = new DetailsTypes.Info();
            result.setLocation(this.location);
            result.setDuration(this.duration);
            result.setSize(this.size);
            result.setProgress(this.progress);
            result.setLocationUser(this.locationUser);
            result.setType(this.type);
            result.setMessages(this.messages);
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
            result.setUser(this.user);
            return result;
         }
      }
   }

   public static final class Type extends ApiEnumeration<DetailsTypes.Type> {
      public static final DetailsTypes.Type SCHEDULED = new DetailsTypes.Type("SCHEDULED");
      public static final DetailsTypes.Type MANUAL = new DetailsTypes.Type("MANUAL");
      private static final long serialVersionUID = 1L;
      private static final DetailsTypes.Type[] $VALUES;
      private static final Map<String, DetailsTypes.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(DetailsTypes.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static DetailsTypes.Type[] values() {
         return (DetailsTypes.Type[])$VALUES.clone();
      }

      public static DetailsTypes.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            DetailsTypes.Type predefined = (DetailsTypes.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new DetailsTypes.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == DetailsTypes.Type.Values._UNKNOWN;
      }

      public DetailsTypes.Type.Values getEnumValue() {
         try {
            return DetailsTypes.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return DetailsTypes.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new DetailsTypes.Type[]{SCHEDULED, MANUAL};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SCHEDULED,
         MANUAL,
         _UNKNOWN;
      }
   }
}
