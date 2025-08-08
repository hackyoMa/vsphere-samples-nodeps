package com.vmware.vcenter.vm.guest;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface PowerTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private PowerTypes.State state;
      private boolean operationsReady;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public PowerTypes.State getState() {
         return this.state;
      }

      public void setState(PowerTypes.State state) {
         this.state = state;
      }

      public boolean getOperationsReady() {
         return this.operationsReady;
      }

      public void setOperationsReady(boolean operationsReady) {
         this.operationsReady = operationsReady;
      }

      public StructType _getType() {
         return PowerDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
         structValue.setField("operations_ready", BindingsUtil.toDataValue(this.operationsReady, this._getType().getField("operations_ready")));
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
         return PowerDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PowerTypes.Info _newInstance(StructValue structValue) {
         return new PowerTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PowerDefinitions.info.getName());
      }

      public static final class Builder {
         private PowerTypes.State state;
         private boolean operationsReady;

         public Builder(PowerTypes.State state, boolean operationsReady) {
            this.state = state;
            this.operationsReady = operationsReady;
         }

         public PowerTypes.Info build() {
            PowerTypes.Info result = new PowerTypes.Info();
            result.setState(this.state);
            result.setOperationsReady(this.operationsReady);
            return result;
         }
      }
   }

   public static final class State extends ApiEnumeration<PowerTypes.State> {
      public static final PowerTypes.State RUNNING = new PowerTypes.State("RUNNING");
      public static final PowerTypes.State SHUTTING_DOWN = new PowerTypes.State("SHUTTING_DOWN");
      public static final PowerTypes.State RESETTING = new PowerTypes.State("RESETTING");
      public static final PowerTypes.State STANDBY = new PowerTypes.State("STANDBY");
      public static final PowerTypes.State NOT_RUNNING = new PowerTypes.State("NOT_RUNNING");
      public static final PowerTypes.State UNAVAILABLE = new PowerTypes.State("UNAVAILABLE");
      private static final long serialVersionUID = 1L;
      private static final PowerTypes.State[] $VALUES;
      private static final Map<String, PowerTypes.State> $NAME_TO_VALUE_MAP;

      private State() {
         super(PowerTypes.State.Values._UNKNOWN.name());
      }

      private State(String name) {
         super(name);
      }

      public static PowerTypes.State[] values() {
         return (PowerTypes.State[])$VALUES.clone();
      }

      public static PowerTypes.State valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            PowerTypes.State predefined = (PowerTypes.State)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new PowerTypes.State(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == PowerTypes.State.Values._UNKNOWN;
      }

      public PowerTypes.State.Values getEnumValue() {
         try {
            return PowerTypes.State.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return PowerTypes.State.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new PowerTypes.State[]{RUNNING, SHUTTING_DOWN, RESETTING, STANDBY, NOT_RUNNING, UNAVAILABLE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         RUNNING,
         SHUTTING_DOWN,
         RESETTING,
         STANDBY,
         NOT_RUNNING,
         UNAVAILABLE,
         _UNKNOWN;
      }
   }
}
