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
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ServicesTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String description;
      private ServicesTypes.State state;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public ServicesTypes.State getState() {
         return this.state;
      }

      public void setState(ServicesTypes.State state) {
         this.state = state;
      }

      public StructType _getType() {
         return ServicesDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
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
         return ServicesDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ServicesTypes.Info _newInstance(StructValue structValue) {
         return new ServicesTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ServicesDefinitions.info.getName());
      }

      public static final class Builder {
         private String description;
         private ServicesTypes.State state;

         public Builder(String description, ServicesTypes.State state) {
            this.description = description;
            this.state = state;
         }

         public ServicesTypes.Info build() {
            ServicesTypes.Info result = new ServicesTypes.Info();
            result.setDescription(this.description);
            result.setState(this.state);
            return result;
         }
      }
   }

   public static final class State extends ApiEnumeration<ServicesTypes.State> {
      public static final ServicesTypes.State STARTING = new ServicesTypes.State("STARTING");
      public static final ServicesTypes.State STOPPING = new ServicesTypes.State("STOPPING");
      public static final ServicesTypes.State STARTED = new ServicesTypes.State("STARTED");
      public static final ServicesTypes.State STOPPED = new ServicesTypes.State("STOPPED");
      private static final long serialVersionUID = 1L;
      private static final ServicesTypes.State[] $VALUES;
      private static final Map<String, ServicesTypes.State> $NAME_TO_VALUE_MAP;

      private State() {
         super(ServicesTypes.State.Values._UNKNOWN.name());
      }

      private State(String name) {
         super(name);
      }

      public static ServicesTypes.State[] values() {
         return (ServicesTypes.State[])$VALUES.clone();
      }

      public static ServicesTypes.State valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ServicesTypes.State predefined = (ServicesTypes.State)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ServicesTypes.State(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ServicesTypes.State.Values._UNKNOWN;
      }

      public ServicesTypes.State.Values getEnumValue() {
         try {
            return ServicesTypes.State.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ServicesTypes.State.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ServicesTypes.State[]{STARTING, STOPPING, STARTED, STOPPED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         STARTING,
         STOPPING,
         STARTED,
         STOPPED,
         _UNKNOWN;
      }
   }
}
