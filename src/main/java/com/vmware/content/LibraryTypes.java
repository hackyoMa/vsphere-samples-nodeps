package com.vmware.content;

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

public interface LibraryTypes {
   String RESOURCE_TYPE = "com.vmware.content.Library";

   public static final class FindSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private LibraryModel.LibraryType type;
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

      public LibraryModel.LibraryType getType() {
         return this.type;
      }

      public void setType(LibraryModel.LibraryType type) {
         this.type = type;
      }

      public StructType _getType() {
         return LibraryDefinitions.findSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
         return LibraryDefinitions.findSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static LibraryTypes.FindSpec _newInstance(StructValue structValue) {
         return new LibraryTypes.FindSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(LibraryDefinitions.findSpec.getName());
      }

      public static final class Builder {
         private String name;
         private LibraryModel.LibraryType type;

         public LibraryTypes.FindSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public LibraryTypes.FindSpec.Builder setType(LibraryModel.LibraryType type) {
            this.type = type;
            return this;
         }

         public LibraryTypes.FindSpec build() {
            LibraryTypes.FindSpec result = new LibraryTypes.FindSpec();
            result.setName(this.name);
            result.setType(this.type);
            return result;
         }
      }
   }
}
