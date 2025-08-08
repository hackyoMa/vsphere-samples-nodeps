package com.vmware.content.library;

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

public interface ItemTypes {
   String RESOURCE_TYPE = "com.vmware.content.library.Item";

   public static final class FindSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String libraryId;
      private String sourceId;
      private String type;
      private Boolean cached;
      protected final StructValue __dynamicStructureFields;

      public FindSpec() {
         this(createEmptyStructValue());
      }

      protected FindSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getLibraryId() {
         return this.libraryId;
      }

      public void setLibraryId(String libraryId) {
         this.libraryId = libraryId;
      }

      public String getSourceId() {
         return this.sourceId;
      }

      public void setSourceId(String sourceId) {
         this.sourceId = sourceId;
      }

      public String getType() {
         return this.type;
      }

      public void setType(String type) {
         this.type = type;
      }

      public Boolean getCached() {
         return this.cached;
      }

      public void setCached(Boolean cached) {
         this.cached = cached;
      }

      public StructType _getType() {
         return ItemDefinitions.findSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("library_id", BindingsUtil.toDataValue(this.libraryId, this._getType().getField("library_id")));
         structValue.setField("source_id", BindingsUtil.toDataValue(this.sourceId, this._getType().getField("source_id")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
         structValue.setField("cached", BindingsUtil.toDataValue(this.cached, this._getType().getField("cached")));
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
         return ItemDefinitions.findSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ItemTypes.FindSpec _newInstance(StructValue structValue) {
         return new ItemTypes.FindSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ItemDefinitions.findSpec.getName());
      }

      public static final class Builder {
         private String name;
         private String libraryId;
         private String sourceId;
         private String type;
         private Boolean cached;

         public ItemTypes.FindSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public ItemTypes.FindSpec.Builder setLibraryId(String libraryId) {
            this.libraryId = libraryId;
            return this;
         }

         public ItemTypes.FindSpec.Builder setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
         }

         public ItemTypes.FindSpec.Builder setType(String type) {
            this.type = type;
            return this;
         }

         public ItemTypes.FindSpec.Builder setCached(Boolean cached) {
            this.cached = cached;
            return this;
         }

         public ItemTypes.FindSpec build() {
            ItemTypes.FindSpec result = new ItemTypes.FindSpec();
            result.setName(this.name);
            result.setLibraryId(this.libraryId);
            result.setSourceId(this.sourceId);
            result.setType(this.type);
            result.setCached(this.cached);
            return result;
         }
      }
   }
}
