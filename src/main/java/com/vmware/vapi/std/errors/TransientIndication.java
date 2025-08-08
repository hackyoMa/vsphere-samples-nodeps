package com.vmware.vapi.std.errors;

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

public final class TransientIndication implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private boolean isTransient;
   protected final StructValue __dynamicStructureFields;

   public TransientIndication(boolean isTransient) {
      this(createEmptyStructValue(), isTransient);
   }

   public TransientIndication() {
      this(createEmptyStructValue());
   }

   protected TransientIndication(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   protected TransientIndication(StructValue __dynamicStructureFields, boolean isTransient) {
      this(__dynamicStructureFields);
      this.isTransient = isTransient;
   }

   public boolean getIsTransient() {
      return this.isTransient;
   }

   public void setIsTransient(boolean isTransient) {
      this.isTransient = isTransient;
   }

   public StructType _getType() {
      return StructDefinitions.transientIndication;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("is_transient", BindingsUtil.toDataValue(this.isTransient, this._getType().getField("is_transient")));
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
      return StructDefinitions.transientIndication;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static TransientIndication _newInstance(StructValue structValue) {
      return new TransientIndication(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.transientIndication.getName());
   }

   public static final class Builder {
      private boolean isTransient;

      public Builder(boolean isTransient) {
         this.isTransient = isTransient;
      }

      public TransientIndication build() {
         TransientIndication result = new TransientIndication();
         result.setIsTransient(this.isTransient);
         return result;
      }
   }
}
