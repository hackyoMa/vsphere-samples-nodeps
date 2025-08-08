package com.vmware.vcenter.hvc.links.sync;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ProvidersTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.hvc.links.sync.Providers";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String provider;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getProvider() {
         return this.provider;
      }

      public void setProvider(String provider) {
         this.provider = provider;
      }

      public StructType _getType() {
         return ProvidersDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("provider", BindingsUtil.toDataValue(this.provider, this._getType().getField("provider")));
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
         return ProvidersDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ProvidersTypes.Summary _newInstance(StructValue structValue) {
         return new ProvidersTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ProvidersDefinitions.summary.getName());
      }

      public static final class Builder {
         private String provider;

         public Builder(String provider) {
            this.provider = provider;
         }

         public ProvidersTypes.Summary build() {
            ProvidersTypes.Summary result = new ProvidersTypes.Summary();
            result.setProvider(this.provider);
            return result;
         }
      }
   }

   public static final class SessionInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ProvidersTypes.SessionInfo.Stage stage;
      private long completedWork;
      private long totalWork;
      private Calendar completionTime;
      private Calendar startTime;
      private LocalizableMessage exception;
      protected final StructValue __dynamicStructureFields;

      public SessionInfo() {
         this(createEmptyStructValue());
      }

      protected SessionInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ProvidersTypes.SessionInfo.Stage getStage() {
         return this.stage;
      }

      public void setStage(ProvidersTypes.SessionInfo.Stage stage) {
         this.stage = stage;
      }

      public long getCompletedWork() {
         return this.completedWork;
      }

      public void setCompletedWork(long completedWork) {
         this.completedWork = completedWork;
      }

      public long getTotalWork() {
         return this.totalWork;
      }

      public void setTotalWork(long totalWork) {
         this.totalWork = totalWork;
      }

      public Calendar getCompletionTime() {
         return this.completionTime;
      }

      public void setCompletionTime(Calendar completionTime) {
         this.completionTime = completionTime;
      }

      public Calendar getStartTime() {
         return this.startTime;
      }

      public void setStartTime(Calendar startTime) {
         this.startTime = startTime;
      }

      public LocalizableMessage getException() {
         return this.exception;
      }

      public void setException(LocalizableMessage exception) {
         this.exception = exception;
      }

      public StructType _getType() {
         return ProvidersDefinitions.sessionInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("stage", BindingsUtil.toDataValue(this.stage, this._getType().getField("stage")));
         structValue.setField("completed_work", BindingsUtil.toDataValue(this.completedWork, this._getType().getField("completed_work")));
         structValue.setField("total_work", BindingsUtil.toDataValue(this.totalWork, this._getType().getField("total_work")));
         structValue.setField("completion_time", BindingsUtil.toDataValue(this.completionTime, this._getType().getField("completion_time")));
         structValue.setField("start_time", BindingsUtil.toDataValue(this.startTime, this._getType().getField("start_time")));
         structValue.setField("exception", BindingsUtil.toDataValue(this.exception, this._getType().getField("exception")));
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
         return ProvidersDefinitions.sessionInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ProvidersTypes.SessionInfo _newInstance(StructValue structValue) {
         return new ProvidersTypes.SessionInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ProvidersDefinitions.sessionInfo.getName());
      }

      public static final class Builder {
         private ProvidersTypes.SessionInfo.Stage stage;
         private long completedWork;
         private long totalWork;
         private Calendar completionTime;
         private Calendar startTime;
         private LocalizableMessage exception;

         public Builder(ProvidersTypes.SessionInfo.Stage stage, long completedWork, long totalWork, Calendar startTime) {
            this.stage = stage;
            this.completedWork = completedWork;
            this.totalWork = totalWork;
            this.startTime = startTime;
         }

         public ProvidersTypes.SessionInfo.Builder setCompletionTime(Calendar completionTime) {
            this.completionTime = completionTime;
            return this;
         }

         public ProvidersTypes.SessionInfo.Builder setException(LocalizableMessage exception) {
            this.exception = exception;
            return this;
         }

         public ProvidersTypes.SessionInfo build() {
            ProvidersTypes.SessionInfo result = new ProvidersTypes.SessionInfo();
            result.setStage(this.stage);
            result.setCompletedWork(this.completedWork);
            result.setTotalWork(this.totalWork);
            result.setCompletionTime(this.completionTime);
            result.setStartTime(this.startTime);
            result.setException(this.exception);
            return result;
         }
      }

      public static final class Stage extends ApiEnumeration<ProvidersTypes.SessionInfo.Stage> {
         public static final ProvidersTypes.SessionInfo.Stage CHANGE_DETECTION = new ProvidersTypes.SessionInfo.Stage("CHANGE_DETECTION");
         public static final ProvidersTypes.SessionInfo.Stage CHANGE_ENUMERATION = new ProvidersTypes.SessionInfo.Stage("CHANGE_ENUMERATION");
         public static final ProvidersTypes.SessionInfo.Stage CHANGE_APPLICATION = new ProvidersTypes.SessionInfo.Stage("CHANGE_APPLICATION");
         public static final ProvidersTypes.SessionInfo.Stage COMPLETED = new ProvidersTypes.SessionInfo.Stage("COMPLETED");
         public static final ProvidersTypes.SessionInfo.Stage FAILED = new ProvidersTypes.SessionInfo.Stage("FAILED");
         public static final ProvidersTypes.SessionInfo.Stage WAITING = new ProvidersTypes.SessionInfo.Stage("WAITING");
         private static final long serialVersionUID = 1L;
         private static final ProvidersTypes.SessionInfo.Stage[] $VALUES;
         private static final Map<String, ProvidersTypes.SessionInfo.Stage> $NAME_TO_VALUE_MAP;

         private Stage() {
            super(ProvidersTypes.SessionInfo.Stage.Values._UNKNOWN.name());
         }

         private Stage(String name) {
            super(name);
         }

         public static ProvidersTypes.SessionInfo.Stage[] values() {
            return (ProvidersTypes.SessionInfo.Stage[])$VALUES.clone();
         }

         public static ProvidersTypes.SessionInfo.Stage valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               ProvidersTypes.SessionInfo.Stage predefined = (ProvidersTypes.SessionInfo.Stage)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new ProvidersTypes.SessionInfo.Stage(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == ProvidersTypes.SessionInfo.Stage.Values._UNKNOWN;
         }

         public ProvidersTypes.SessionInfo.Stage.Values getEnumValue() {
            try {
               return ProvidersTypes.SessionInfo.Stage.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return ProvidersTypes.SessionInfo.Stage.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new ProvidersTypes.SessionInfo.Stage[]{CHANGE_DETECTION, CHANGE_ENUMERATION, CHANGE_APPLICATION, COMPLETED, FAILED, WAITING};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            CHANGE_DETECTION,
            CHANGE_ENUMERATION,
            CHANGE_APPLICATION,
            COMPLETED,
            FAILED,
            WAITING,
            _UNKNOWN;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Calendar lastSyncTime;
      private ProvidersTypes.Status status;
      private long pollingIntervalInSeconds;
      private ProvidersTypes.SessionInfo currentSessionInfo;
      private LocalizableMessage statusMessage;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Calendar getLastSyncTime() {
         return this.lastSyncTime;
      }

      public void setLastSyncTime(Calendar lastSyncTime) {
         this.lastSyncTime = lastSyncTime;
      }

      public ProvidersTypes.Status getStatus() {
         return this.status;
      }

      public void setStatus(ProvidersTypes.Status status) {
         this.status = status;
      }

      public long getPollingIntervalInSeconds() {
         return this.pollingIntervalInSeconds;
      }

      public void setPollingIntervalInSeconds(long pollingIntervalInSeconds) {
         this.pollingIntervalInSeconds = pollingIntervalInSeconds;
      }

      public ProvidersTypes.SessionInfo getCurrentSessionInfo() {
         return this.currentSessionInfo;
      }

      public void setCurrentSessionInfo(ProvidersTypes.SessionInfo currentSessionInfo) {
         this.currentSessionInfo = currentSessionInfo;
      }

      public LocalizableMessage getStatusMessage() {
         return this.statusMessage;
      }

      public void setStatusMessage(LocalizableMessage statusMessage) {
         this.statusMessage = statusMessage;
      }

      public StructType _getType() {
         return ProvidersDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("last_sync_time", BindingsUtil.toDataValue(this.lastSyncTime, this._getType().getField("last_sync_time")));
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("polling_interval_in_seconds", BindingsUtil.toDataValue(this.pollingIntervalInSeconds, this._getType().getField("polling_interval_in_seconds")));
         structValue.setField("current_session_info", BindingsUtil.toDataValue(this.currentSessionInfo, this._getType().getField("current_session_info")));
         structValue.setField("status_message", BindingsUtil.toDataValue(this.statusMessage, this._getType().getField("status_message")));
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
         return ProvidersDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ProvidersTypes.Info _newInstance(StructValue structValue) {
         return new ProvidersTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ProvidersDefinitions.info.getName());
      }

      public static final class Builder {
         private Calendar lastSyncTime;
         private ProvidersTypes.Status status;
         private long pollingIntervalInSeconds;
         private ProvidersTypes.SessionInfo currentSessionInfo;
         private LocalizableMessage statusMessage;

         public Builder(ProvidersTypes.Status status, long pollingIntervalInSeconds) {
            this.status = status;
            this.pollingIntervalInSeconds = pollingIntervalInSeconds;
         }

         public ProvidersTypes.Info.Builder setLastSyncTime(Calendar lastSyncTime) {
            this.lastSyncTime = lastSyncTime;
            return this;
         }

         public ProvidersTypes.Info.Builder setCurrentSessionInfo(ProvidersTypes.SessionInfo currentSessionInfo) {
            this.currentSessionInfo = currentSessionInfo;
            return this;
         }

         public ProvidersTypes.Info.Builder setStatusMessage(LocalizableMessage statusMessage) {
            this.statusMessage = statusMessage;
            return this;
         }

         public ProvidersTypes.Info build() {
            ProvidersTypes.Info result = new ProvidersTypes.Info();
            result.setLastSyncTime(this.lastSyncTime);
            result.setStatus(this.status);
            result.setPollingIntervalInSeconds(this.pollingIntervalInSeconds);
            result.setCurrentSessionInfo(this.currentSessionInfo);
            result.setStatusMessage(this.statusMessage);
            return result;
         }
      }
   }

   public static final class Status extends ApiEnumeration<ProvidersTypes.Status> {
      public static final ProvidersTypes.Status SUCCEEDED = new ProvidersTypes.Status("SUCCEEDED");
      public static final ProvidersTypes.Status FAILED = new ProvidersTypes.Status("FAILED");
      public static final ProvidersTypes.Status NO_SYNC_FOUND = new ProvidersTypes.Status("NO_SYNC_FOUND");
      private static final long serialVersionUID = 1L;
      private static final ProvidersTypes.Status[] $VALUES;
      private static final Map<String, ProvidersTypes.Status> $NAME_TO_VALUE_MAP;

      private Status() {
         super(ProvidersTypes.Status.Values._UNKNOWN.name());
      }

      private Status(String name) {
         super(name);
      }

      public static ProvidersTypes.Status[] values() {
         return (ProvidersTypes.Status[])$VALUES.clone();
      }

      public static ProvidersTypes.Status valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ProvidersTypes.Status predefined = (ProvidersTypes.Status)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ProvidersTypes.Status(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ProvidersTypes.Status.Values._UNKNOWN;
      }

      public ProvidersTypes.Status.Values getEnumValue() {
         try {
            return ProvidersTypes.Status.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ProvidersTypes.Status.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ProvidersTypes.Status[]{SUCCEEDED, FAILED, NO_SYNC_FOUND};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SUCCEEDED,
         FAILED,
         NO_SYNC_FOUND,
         _UNKNOWN;
      }
   }
}
