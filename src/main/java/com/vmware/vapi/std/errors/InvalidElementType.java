package com.vmware.vapi.std.errors;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.ErrorType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Set;

public class InvalidElementType extends Error implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;

   public InvalidElementType(List<LocalizableMessage> messages, Structure data) {
      this(createEmptyStructValue(), messages, data);
   }

   public InvalidElementType() {
      this(createEmptyStructValue());
   }

   protected InvalidElementType(StructValue __dynamicStructureFields) {
      super(__dynamicStructureFields);
   }

   protected InvalidElementType(StructValue __dynamicStructureFields, List<LocalizableMessage> messages, Structure data) {
      super(__dynamicStructureFields, messages, data);
   }

   public ErrorType _getType() {
      return StructDefinitions.invalidElementType;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      super._updateDataValue(structValue);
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

   public String getMessage() {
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

   public static ErrorType _getClassType() {
      return StructDefinitions.invalidElementType;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static InvalidElementType _newInstance(StructValue structValue) {
      return new InvalidElementType(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new ErrorValue(StructDefinitions.invalidElementType.getName());
   }

   public static final class Builder {
      private List<LocalizableMessage> messages;
      private Structure data;

      public Builder(List<LocalizableMessage> messages) {
         this.messages = messages;
      }

      public InvalidElementType.Builder setData(Structure data) {
         this.data = data;
         return this;
      }

      public InvalidElementType build() {
         InvalidElementType result = new InvalidElementType();
         result.setMessages(this.messages);
         result.setData(this.data);
         return result;
      }
   }
}
