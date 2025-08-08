package com.vmware.appliance.access;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ShellTypes {
   public static final class ShellConfig implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean enabled;
      private long timeout;
      protected final StructValue __dynamicStructureFields;

      public ShellConfig() {
         this(createEmptyStructValue());
      }

      protected ShellConfig(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getEnabled() {
         return this.enabled;
      }

      public void setEnabled(boolean enabled) {
         this.enabled = enabled;
      }

      public long getTimeout() {
         return this.timeout;
      }

      public void setTimeout(long timeout) {
         this.timeout = timeout;
      }

      public StructType _getType() {
         return ShellDefinitions.shellConfig;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
         structValue.setField("timeout", BindingsUtil.toDataValue(this.timeout, this._getType().getField("timeout")));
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
         return ShellDefinitions.shellConfig;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ShellTypes.ShellConfig _newInstance(StructValue structValue) {
         return new ShellTypes.ShellConfig(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ShellDefinitions.shellConfig.getName());
      }

      public static final class Builder {
         private boolean enabled;
         private long timeout;

         public Builder(boolean enabled, long timeout) {
            this.enabled = enabled;
            this.timeout = timeout;
         }

         public ShellTypes.ShellConfig build() {
            ShellTypes.ShellConfig result = new ShellTypes.ShellConfig();
            result.setEnabled(this.enabled);
            result.setTimeout(this.timeout);
            return result;
         }
      }
   }
}
