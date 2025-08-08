package com.vmware.cis.tagging;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class CategoryModel implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String id;
   private String name;
   private String description;
   private CategoryModel.Cardinality cardinality;
   private Set<String> associableTypes;
   private Set<String> usedBy;
   protected final StructValue __dynamicStructureFields;

   public CategoryModel() {
      this(createEmptyStructValue());
   }

   protected CategoryModel(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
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

   public Set<String> getUsedBy() {
      return this.usedBy;
   }

   public void setUsedBy(Set<String> usedBy) {
      this.usedBy = usedBy;
   }

   public StructType _getType() {
      return StructDefinitions.categoryModel;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("cardinality", BindingsUtil.toDataValue(this.cardinality, this._getType().getField("cardinality")));
      structValue.setField("associable_types", BindingsUtil.toDataValue(this.associableTypes, this._getType().getField("associable_types")));
      structValue.setField("used_by", BindingsUtil.toDataValue(this.usedBy, this._getType().getField("used_by")));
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
      return StructDefinitions.categoryModel;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static CategoryModel _newInstance(StructValue structValue) {
      return new CategoryModel(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.categoryModel.getName());
   }

   public static final class Builder {
      private String id;
      private String name;
      private String description;
      private CategoryModel.Cardinality cardinality;
      private Set<String> associableTypes;
      private Set<String> usedBy;

      public Builder(String id, String name, String description, CategoryModel.Cardinality cardinality, Set<String> associableTypes, Set<String> usedBy) {
         this.id = id;
         this.name = name;
         this.description = description;
         this.cardinality = cardinality;
         this.associableTypes = associableTypes;
         this.usedBy = usedBy;
      }

      public CategoryModel build() {
         CategoryModel result = new CategoryModel();
         result.setId(this.id);
         result.setName(this.name);
         result.setDescription(this.description);
         result.setCardinality(this.cardinality);
         result.setAssociableTypes(this.associableTypes);
         result.setUsedBy(this.usedBy);
         return result;
      }
   }

   public static final class Cardinality extends ApiEnumeration<CategoryModel.Cardinality> {
      public static final CategoryModel.Cardinality SINGLE = new CategoryModel.Cardinality("SINGLE");
      public static final CategoryModel.Cardinality MULTIPLE = new CategoryModel.Cardinality("MULTIPLE");
      private static final long serialVersionUID = 1L;
      private static final CategoryModel.Cardinality[] $VALUES;
      private static final Map<String, CategoryModel.Cardinality> $NAME_TO_VALUE_MAP;

      private Cardinality() {
         super(CategoryModel.Cardinality.Values._UNKNOWN.name());
      }

      private Cardinality(String name) {
         super(name);
      }

      public static CategoryModel.Cardinality[] values() {
         return (CategoryModel.Cardinality[])$VALUES.clone();
      }

      public static CategoryModel.Cardinality valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            CategoryModel.Cardinality predefined = (CategoryModel.Cardinality)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new CategoryModel.Cardinality(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == CategoryModel.Cardinality.Values._UNKNOWN;
      }

      public CategoryModel.Cardinality.Values getEnumValue() {
         try {
            return CategoryModel.Cardinality.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return CategoryModel.Cardinality.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new CategoryModel.Cardinality[]{SINGLE, MULTIPLE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SINGLE,
         MULTIPLE,
         _UNKNOWN;
      }
   }
}
