package com.vmware.vcenter.deployment;

import com.vmware.cis.task.Progress;
import com.vmware.cis.task.Status;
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
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ImportHistoryTypes {
   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String description;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public StructType _getType() {
         return ImportHistoryDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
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
         return ImportHistoryDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ImportHistoryTypes.CreateSpec _newInstance(StructValue structValue) {
         return new ImportHistoryTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ImportHistoryDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private String name;
         private String description;

         public Builder(String name, String description) {
            this.name = name;
            this.description = description;
         }

         public ImportHistoryTypes.CreateSpec build() {
            ImportHistoryTypes.CreateSpec result = new ImportHistoryTypes.CreateSpec();
            result.setName(this.name);
            result.setDescription(this.description);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Progress progress;
      private Notifications result;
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

      public Progress getProgress() {
         return this.progress;
      }

      public void setProgress(Progress progress) {
         this.progress = progress;
      }

      public Notifications getResult() {
         return this.result;
      }

      public void setResult(Notifications result) {
         this.result = result;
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
         return ImportHistoryDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("progress", BindingsUtil.toDataValue(this.progress, this._getType().getField("progress")));
         structValue.setField("result", BindingsUtil.toDataValue(this.result, this._getType().getField("result")));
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
         return ImportHistoryDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ImportHistoryTypes.Info _newInstance(StructValue structValue) {
         return new ImportHistoryTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ImportHistoryDefinitions.info.getName());
      }

      public static final class Builder {
         private Progress progress;
         private Notifications result;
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

         public Builder(LocalizableMessage description, String service, String operation, Status status, boolean cancelable) {
            this.description = description;
            this.service = service;
            this.operation = operation;
            this.status = status;
            this.cancelable = cancelable;
         }

         public ImportHistoryTypes.Info.Builder setProgress(Progress progress) {
            this.progress = progress;
            return this;
         }

         public ImportHistoryTypes.Info.Builder setResult(Notifications result) {
            this.result = result;
            return this;
         }

         public ImportHistoryTypes.Info.Builder setParent(String parent) {
            this.parent = parent;
            return this;
         }

         public ImportHistoryTypes.Info.Builder setTarget(DynamicID target) {
            this.target = target;
            return this;
         }

         public ImportHistoryTypes.Info.Builder setError(ApiError error) {
            this.error = error;
            return this;
         }

         public ImportHistoryTypes.Info.Builder setStartTime(Calendar startTime) {
            this.startTime = startTime;
            return this;
         }

         public ImportHistoryTypes.Info.Builder setEndTime(Calendar endTime) {
            this.endTime = endTime;
            return this;
         }

         public ImportHistoryTypes.Info.Builder setUser(String user) {
            this.user = user;
            return this;
         }

         public ImportHistoryTypes.Info build() {
            ImportHistoryTypes.Info result = new ImportHistoryTypes.Info();
            result.setProgress(this.progress);
            result.setResult(this.result);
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
}
