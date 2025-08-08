package com.vmware.vcenter.vm.guest;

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

public interface LocalFilesystemTypes {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long capacity;
      private long freeSpace;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getCapacity() {
         return this.capacity;
      }

      public void setCapacity(long capacity) {
         this.capacity = capacity;
      }

      public long getFreeSpace() {
         return this.freeSpace;
      }

      public void setFreeSpace(long freeSpace) {
         this.freeSpace = freeSpace;
      }

      public StructType _getType() {
         return LocalFilesystemDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("capacity", BindingsUtil.toDataValue(this.capacity, this._getType().getField("capacity")));
         structValue.setField("free_space", BindingsUtil.toDataValue(this.freeSpace, this._getType().getField("free_space")));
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
         return LocalFilesystemDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LocalFilesystemTypes.Info _newInstance(StructValue structValue) {
         return new LocalFilesystemTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LocalFilesystemDefinitions.info.getName());
      }

      public static final class Builder {
         private long capacity;
         private long freeSpace;

         public Builder(long capacity, long freeSpace) {
            this.capacity = capacity;
            this.freeSpace = freeSpace;
         }

         public LocalFilesystemTypes.Info build() {
            LocalFilesystemTypes.Info result = new LocalFilesystemTypes.Info();
            result.setCapacity(this.capacity);
            result.setFreeSpace(this.freeSpace);
            return result;
         }
      }
   }
}
