package com.vmware.cis.tagging;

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

public interface CategoryTypes {
   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String description;
      private CategoryModel.Cardinality cardinality;
      private Set<String> associableTypes;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public CategoryModel.Cardinality getCardinality() {
         return this.cardinality;
      }

      public void setCardinality(CategoryModel.Cardinality cardinality) {
         this.cardinality = cardinality;
      }

      public Set<String> getAssociableTypes() {
         return this.associableTypes;
      }

      public void setAssociableTypes(Set<String> associableTypes) {
         this.associableTypes = associableTypes;
      }

      public StructType _getType() {
         return CategoryDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("cardinality", BindingsUtil.toDataValue(this.cardinality, this._getType().getField("cardinality")));
         structValue.setField("associable_types", BindingsUtil.toDataValue(this.associableTypes, this._getType().getField("associable_types")));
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
         return CategoryDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CategoryTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new CategoryTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CategoryDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private String name;
         private String description;
         private CategoryModel.Cardinality cardinality;
         private Set<String> associableTypes;

         public CategoryTypes.UpdateSpec.Builder setName(String name) {
            this.name = name;
            return this;
         }

         public CategoryTypes.UpdateSpec.Builder setDescription(String description) {
            this.description = description;
            return this;
         }

         public CategoryTypes.UpdateSpec.Builder setCardinality(CategoryModel.Cardinality cardinality) {
            this.cardinality = cardinality;
            return this;
         }

         public CategoryTypes.UpdateSpec.Builder setAssociableTypes(Set<String> associableTypes) {
            this.associableTypes = associableTypes;
            return this;
         }

         public CategoryTypes.UpdateSpec build() {
            CategoryTypes.UpdateSpec result = new CategoryTypes.UpdateSpec();
            result.setName(this.name);
            result.setDescription(this.description);
            result.setCardinality(this.cardinality);
            result.setAssociableTypes(this.associableTypes);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String description;
      private CategoryModel.Cardinality cardinality;
      private Set<String> associableTypes;
      private String categoryId;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public CategoryModel.Cardinality getCardinality() {
         return this.cardinality;
      }

      public void setCardinality(CategoryModel.Cardinality cardinality) {
         this.cardinality = cardinality;
      }

      public Set<String> getAssociableTypes() {
         return this.associableTypes;
      }

      public void setAssociableTypes(Set<String> associableTypes) {
         this.associableTypes = associableTypes;
      }

      public String getCategoryId() {
         return this.categoryId;
      }

      public void setCategoryId(String categoryId) {
         this.categoryId = categoryId;
      }

      public StructType _getType() {
         return CategoryDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
         structValue.setField("cardinality", BindingsUtil.toDataValue(this.cardinality, this._getType().getField("cardinality")));
         structValue.setField("associable_types", BindingsUtil.toDataValue(this.associableTypes, this._getType().getField("associable_types")));
         structValue.setField("category_id", BindingsUtil.toDataValue(this.categoryId, this._getType().getField("category_id")));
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
         return CategoryDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static CategoryTypes.CreateSpec _newInstance(StructValue structValue) {
         return new CategoryTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(CategoryDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private String name;
         private String description;
         private CategoryModel.Cardinality cardinality;
         private Set<String> associableTypes;
         private String categoryId;

         public Builder(String name, String description, CategoryModel.Cardinality cardinality, Set<String> associableTypes) {
            this.name = name;
            this.description = description;
            this.cardinality = cardinality;
            this.associableTypes = associableTypes;
         }

         public CategoryTypes.CreateSpec.Builder setCategoryId(String categoryId) {
            this.categoryId = categoryId;
            return this;
         }

         public CategoryTypes.CreateSpec build() {
            CategoryTypes.CreateSpec result = new CategoryTypes.CreateSpec();
            result.setName(this.name);
            result.setDescription(this.description);
            result.setCardinality(this.cardinality);
            result.setAssociableTypes(this.associableTypes);
            result.setCategoryId(this.categoryId);
            return result;
         }
      }
   }
}
