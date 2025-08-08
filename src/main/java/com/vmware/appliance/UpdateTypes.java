package com.vmware.appliance;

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
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface UpdateTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private UpdateTypes.State state;
      private TaskInfo task;
      private String version;
      private Calendar latestQueryTime;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public UpdateTypes.State getState() {
         return this.state;
      }

      public void setState(UpdateTypes.State state) {
         this.state = state;
      }

      public TaskInfo getTask() {
         return this.task;
      }

      public void setTask(TaskInfo task) {
         this.task = task;
      }

      public String getVersion() {
         return this.version;
      }

      public void setVersion(String version) {
         this.version = version;
      }

      public Calendar getLatestQueryTime() {
         return this.latestQueryTime;
      }

      public void setLatestQueryTime(Calendar latestQueryTime) {
         this.latestQueryTime = latestQueryTime;
      }

      public StructType _getType() {
         return UpdateDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
         structValue.setField("task", BindingsUtil.toDataValue(this.task, this._getType().getField("task")));
         structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
         structValue.setField("latest_query_time", BindingsUtil.toDataValue(this.latestQueryTime, this._getType().getField("latest_query_time")));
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
         return UpdateDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static UpdateTypes.Info _newInstance(StructValue structValue) {
         return new UpdateTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(UpdateDefinitions.info.getName());
      }

      public static final class Builder {
         private UpdateTypes.State state;
         private TaskInfo task;
         private String version;
         private Calendar latestQueryTime;

         public Builder(UpdateTypes.State state, String version) {
            this.state = state;
            this.version = version;
         }

         public UpdateTypes.Info.Builder setTask(TaskInfo task) {
            this.task = task;
            return this;
         }

         public UpdateTypes.Info.Builder setLatestQueryTime(Calendar latestQueryTime) {
            this.latestQueryTime = latestQueryTime;
            return this;
         }

         public UpdateTypes.Info build() {
            UpdateTypes.Info result = new UpdateTypes.Info();
            result.setState(this.state);
            result.setTask(this.task);
            result.setVersion(this.version);
            result.setLatestQueryTime(this.latestQueryTime);
            return result;
         }
      }
   }

   public static final class State extends ApiEnumeration<UpdateTypes.State> {
      public static final UpdateTypes.State UP_TO_DATE = new UpdateTypes.State("UP_TO_DATE");
      public static final UpdateTypes.State UPDATES_PENDING = new UpdateTypes.State("UPDATES_PENDING");
      public static final UpdateTypes.State STAGE_IN_PROGRESS = new UpdateTypes.State("STAGE_IN_PROGRESS");
      public static final UpdateTypes.State INSTALL_IN_PROGRESS = new UpdateTypes.State("INSTALL_IN_PROGRESS");
      public static final UpdateTypes.State INSTALL_FAILED = new UpdateTypes.State("INSTALL_FAILED");
      public static final UpdateTypes.State ROLLBACK_IN_PROGRESS = new UpdateTypes.State("ROLLBACK_IN_PROGRESS");
      private static final long serialVersionUID = 1L;
      private static final UpdateTypes.State[] $VALUES;
      private static final Map<String, UpdateTypes.State> $NAME_TO_VALUE_MAP;

      private State() {
         super(UpdateTypes.State.Values._UNKNOWN.name());
      }

      private State(String name) {
         super(name);
      }

      public static UpdateTypes.State[] values() {
         return (UpdateTypes.State[])$VALUES.clone();
      }

      public static UpdateTypes.State valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            UpdateTypes.State predefined = (UpdateTypes.State)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new UpdateTypes.State(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == UpdateTypes.State.Values._UNKNOWN;
      }

      public UpdateTypes.State.Values getEnumValue() {
         try {
            return UpdateTypes.State.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return UpdateTypes.State.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new UpdateTypes.State[]{UP_TO_DATE, UPDATES_PENDING, STAGE_IN_PROGRESS, INSTALL_IN_PROGRESS, INSTALL_FAILED, ROLLBACK_IN_PROGRESS};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         UP_TO_DATE,
         UPDATES_PENDING,
         STAGE_IN_PROGRESS,
         INSTALL_IN_PROGRESS,
         INSTALL_FAILED,
         ROLLBACK_IN_PROGRESS,
         _UNKNOWN;
      }
   }
}
