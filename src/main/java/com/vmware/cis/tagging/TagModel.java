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

public final class TagModel implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String id;
   private String categoryId;
   private String name;
   private String description;
   private Set<String> usedBy;
   protected final StructValue __dynamicStructureFields;

   public TagModel() {
      this(createEmptyStructValue());
   }

   protected TagModel(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getCategoryId() {
      return this.categoryId;
   }

   public void setCategoryId(String categoryId) {
      this.categoryId = categoryId;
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

   public Set<String> getUsedBy() {
      return this.usedBy;
   }

   public void setUsedBy(Set<String> usedBy) {
      this.usedBy = usedBy;
   }

   public StructType _getType() {
      return StructDefinitions.tagModel;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("category_id", BindingsUtil.toDataValue(this.categoryId, this._getType().getField("category_id")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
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
      return StructDefinitions.tagModel;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static TagModel _newInstance(StructValue structValue) {
      return new TagModel(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.tagModel.getName());
   }

   public static final class Builder {
      private String id;
      private String categoryId;
      private String name;
      private String description;
      private Set<String> usedBy;

      public Builder(String id, String categoryId, String name, String description, Set<String> usedBy) {
         this.id = id;
         this.categoryId = categoryId;
         this.name = name;
         this.description = description;
         this.usedBy = usedBy;
      }

      public TagModel build() {
         TagModel result = new TagModel();
         result.setId(this.id);
         result.setCategoryId(this.categoryId);
         result.setName(this.name);
         result.setDescription(this.description);
         result.setUsedBy(this.usedBy);
         return result;
      }
   }
}
