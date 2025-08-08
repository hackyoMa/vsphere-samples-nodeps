package com.vmware.vapi.std.introspection;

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

public interface ProviderTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private String checksum;
      protected final StructValue __dynamicStructureFields;

      public Info(String id, String checksum) {
         this(createEmptyStructValue(), id, checksum);
      }

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      protected Info(StructValue __dynamicStructureFields, String id, String checksum) {
         this(__dynamicStructureFields);
         this.id = id;
         this.checksum = checksum;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public String getChecksum() {
         return this.checksum;
      }

      public void setChecksum(String checksum) {
         this.checksum = checksum;
      }

      public StructType _getType() {
         return ProviderDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("checksum", BindingsUtil.toDataValue(this.checksum, this._getType().getField("checksum")));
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
         return ProviderDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ProviderTypes.Info _newInstance(StructValue structValue) {
         return new ProviderTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ProviderDefinitions.info.getName());
      }

      public static final class Builder {
         private String id;
         private String checksum;

         public Builder(String id, String checksum) {
            this.id = id;
            this.checksum = checksum;
         }

         public ProviderTypes.Info build() {
            ProviderTypes.Info result = new ProviderTypes.Info();
            result.setId(this.id);
            result.setChecksum(this.checksum);
            return result;
         }
      }
   }
}
