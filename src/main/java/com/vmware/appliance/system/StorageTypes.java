package com.vmware.appliance.system;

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

public interface StorageTypes {
   public static final class StorageChange implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private long oldSize;
      private long newSize;
      protected final StructValue __dynamicStructureFields;

      public StorageChange() {
         this(createEmptyStructValue());
      }

      protected StorageChange(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public long getOldSize() {
         return this.oldSize;
      }

      public void setOldSize(long oldSize) {
         this.oldSize = oldSize;
      }

      public long getNewSize() {
         return this.newSize;
      }

      public void setNewSize(long newSize) {
         this.newSize = newSize;
      }

      public StructType _getType() {
         return StorageDefinitions.storageChange;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("old_size", BindingsUtil.toDataValue(this.oldSize, this._getType().getField("old_size")));
         structValue.setField("new_size", BindingsUtil.toDataValue(this.newSize, this._getType().getField("new_size")));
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
         return StorageDefinitions.storageChange;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static StorageTypes.StorageChange _newInstance(StructValue structValue) {
         return new StorageTypes.StorageChange(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(StorageDefinitions.storageChange.getName());
      }

      public static final class Builder {
         private long oldSize;
         private long newSize;

         public Builder(long oldSize, long newSize) {
            this.oldSize = oldSize;
            this.newSize = newSize;
         }

         public StorageTypes.StorageChange build() {
            StorageTypes.StorageChange result = new StorageTypes.StorageChange();
            result.setOldSize(this.oldSize);
            result.setNewSize(this.newSize);
            return result;
         }
      }
   }

   public static final class StorageMapping implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String disk;
      private String partition;
      private LocalizableMessage description;
      protected final StructValue __dynamicStructureFields;

      public StorageMapping() {
         this(createEmptyStructValue());
      }

      protected StorageMapping(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDisk() {
         return this.disk;
      }

      public void setDisk(String disk) {
         this.disk = disk;
      }

      public String getPartition() {
         return this.partition;
      }

      public void setPartition(String partition) {
         this.partition = partition;
      }

      public LocalizableMessage getDescription() {
         return this.description;
      }

      public void setDescription(LocalizableMessage description) {
         this.description = description;
      }

      public StructType _getType() {
         return StorageDefinitions.storageMapping;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("disk", BindingsUtil.toDataValue(this.disk, this._getType().getField("disk")));
         structValue.setField("partition", BindingsUtil.toDataValue(this.partition, this._getType().getField("partition")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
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
         return StorageDefinitions.storageMapping;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static StorageTypes.StorageMapping _newInstance(StructValue structValue) {
         return new StorageTypes.StorageMapping(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(StorageDefinitions.storageMapping.getName());
      }

      public static final class Builder {
         private String disk;
         private String partition;
         private LocalizableMessage description;

         public Builder(String disk, String partition) {
            this.disk = disk;
            this.partition = partition;
         }

         public StorageTypes.StorageMapping.Builder setDescription(LocalizableMessage description) {
            this.description = description;
            return this;
         }

         public StorageTypes.StorageMapping build() {
            StorageTypes.StorageMapping result = new StorageTypes.StorageMapping();
            result.setDisk(this.disk);
            result.setPartition(this.partition);
            result.setDescription(this.description);
            return result;
         }
      }
   }
}
