package com.vmware.appliance.local_accounts;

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

public interface PolicyTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Long maxDays;
      private Long minDays;
      private Long warnDays;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Long getMaxDays() {
         return this.maxDays;
      }

      public void setMaxDays(Long maxDays) {
         this.maxDays = maxDays;
      }

      public Long getMinDays() {
         return this.minDays;
      }

      public void setMinDays(Long minDays) {
         this.minDays = minDays;
      }

      public Long getWarnDays() {
         return this.warnDays;
      }

      public void setWarnDays(Long warnDays) {
         this.warnDays = warnDays;
      }

      public StructType _getType() {
         return PolicyDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("max_days", BindingsUtil.toDataValue(this.maxDays, this._getType().getField("max_days")));
         structValue.setField("min_days", BindingsUtil.toDataValue(this.minDays, this._getType().getField("min_days")));
         structValue.setField("warn_days", BindingsUtil.toDataValue(this.warnDays, this._getType().getField("warn_days")));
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
         return PolicyDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PolicyTypes.Info _newInstance(StructValue structValue) {
         return new PolicyTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PolicyDefinitions.info.getName());
      }

      public static final class Builder {
         private Long maxDays;
         private Long minDays;
         private Long warnDays;

         public PolicyTypes.Info.Builder setMaxDays(Long maxDays) {
            this.maxDays = maxDays;
            return this;
         }

         public PolicyTypes.Info.Builder setMinDays(Long minDays) {
            this.minDays = minDays;
            return this;
         }

         public PolicyTypes.Info.Builder setWarnDays(Long warnDays) {
            this.warnDays = warnDays;
            return this;
         }

         public PolicyTypes.Info build() {
            PolicyTypes.Info result = new PolicyTypes.Info();
            result.setMaxDays(this.maxDays);
            result.setMinDays(this.minDays);
            result.setWarnDays(this.warnDays);
            return result;
         }
      }
   }
}
