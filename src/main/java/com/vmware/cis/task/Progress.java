package com.vmware.cis.task;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class Progress implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private long total;
   private long completed;
   private LocalizableMessage message;
   protected final StructValue __dynamicStructureFields;

   public Progress() {
      this(createEmptyStructValue());
   }

   protected Progress(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public long getTotal() {
      return this.total;
   }

   public void setTotal(long total) {
      this.total = total;
   }

   public long getCompleted() {
      return this.completed;
   }

   public void setCompleted(long completed) {
      this.completed = completed;
   }

   public LocalizableMessage getMessage() {
      return this.message;
   }

   public void setMessage(LocalizableMessage message) {
      this.message = message;
   }

   public StructType _getType() {
      return StructDefinitions.progress;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("total", BindingsUtil.toDataValue(this.total, this._getType().getField("total")));
      structValue.setField("completed", BindingsUtil.toDataValue(this.completed, this._getType().getField("completed")));
      structValue.setField("message", BindingsUtil.toDataValue(this.message, this._getType().getField("message")));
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
      return StructDefinitions.progress;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Progress _newInstance(StructValue structValue) {
      return new Progress(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.progress.getName());
   }

   public static final class Builder {
      private long total;
      private long completed;
      private LocalizableMessage message;

      public Builder(long total, long completed, LocalizableMessage message) {
         this.total = total;
         this.completed = completed;
         this.message = message;
      }

      public Progress build() {
         Progress result = new Progress();
         result.setTotal(this.total);
         result.setCompleted(this.completed);
         result.setMessage(this.message);
         return result;
      }
   }
}
