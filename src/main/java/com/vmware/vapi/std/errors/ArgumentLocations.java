package com.vmware.vapi.std.errors;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ArgumentLocations implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String primary;
   private List<String> secondary;
   protected final StructValue __dynamicStructureFields;

   public ArgumentLocations(String primary, List<String> secondary) {
      this(createEmptyStructValue(), primary, secondary);
   }

   public ArgumentLocations() {
      this(createEmptyStructValue());
   }

   protected ArgumentLocations(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   protected ArgumentLocations(StructValue __dynamicStructureFields, String primary, List<String> secondary) {
      this(__dynamicStructureFields);
      this.primary = primary;
      this.secondary = secondary;
   }

   public String getPrimary() {
      return this.primary;
   }

   public void setPrimary(String primary) {
      this.primary = primary;
   }

   public List<String> getSecondary() {
      return this.secondary;
   }

   public void setSecondary(List<String> secondary) {
      this.secondary = secondary;
   }

   public StructType _getType() {
      return StructDefinitions.argumentLocations;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("primary", BindingsUtil.toDataValue(this.primary, this._getType().getField("primary")));
      structValue.setField("secondary", BindingsUtil.toDataValue(this.secondary, this._getType().getField("secondary")));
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
      return StructDefinitions.argumentLocations;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ArgumentLocations _newInstance(StructValue structValue) {
      return new ArgumentLocations(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.argumentLocations.getName());
   }

   public static final class Builder {
      private String primary;
      private List<String> secondary;

      public Builder(String primary, List<String> secondary) {
         this.primary = primary;
         this.secondary = secondary;
      }

      public ArgumentLocations build() {
         ArgumentLocations result = new ArgumentLocations();
         result.setPrimary(this.primary);
         result.setSecondary(this.secondary);
         return result;
      }
   }
}
