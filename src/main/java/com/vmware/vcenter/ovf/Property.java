package com.vmware.vcenter.ovf;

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

public final class Property implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String classId;
   private String id;
   private String instanceId;
   private String category;
   private Boolean uiOptional;
   private String label;
   private String description;
   private String type;
   private String value;
   protected final StructValue __dynamicStructureFields;

   public Property() {
      this(createEmptyStructValue());
   }

   protected Property(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getClassId() {
      return this.classId;
   }

   public void setClassId(String classId) {
      this.classId = classId;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getInstanceId() {
      return this.instanceId;
   }

   public void setInstanceId(String instanceId) {
      this.instanceId = instanceId;
   }

   public String getCategory() {
      return this.category;
   }

   public void setCategory(String category) {
      this.category = category;
   }

   public Boolean getUiOptional() {
      return this.uiOptional;
   }

   public void setUiOptional(Boolean uiOptional) {
      this.uiOptional = uiOptional;
   }

   public String getLabel() {
      return this.label;
   }

   public void setLabel(String label) {
      this.label = label;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public StructType _getType() {
      return StructDefinitions.property;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("class_id", BindingsUtil.toDataValue(this.classId, this._getType().getField("class_id")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("instance_id", BindingsUtil.toDataValue(this.instanceId, this._getType().getField("instance_id")));
      structValue.setField("category", BindingsUtil.toDataValue(this.category, this._getType().getField("category")));
      structValue.setField("ui_optional", BindingsUtil.toDataValue(this.uiOptional, this._getType().getField("ui_optional")));
      structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("value", BindingsUtil.toDataValue(this.value, this._getType().getField("value")));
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
      return StructDefinitions.property;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Property _newInstance(StructValue structValue) {
      return new Property(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.property.getName());
   }

   public static final class Builder {
      private String classId;
      private String id;
      private String instanceId;
      private String category;
      private Boolean uiOptional;
      private String label;
      private String description;
      private String type;
      private String value;

      public Property.Builder setClassId(String classId) {
         this.classId = classId;
         return this;
      }

      public Property.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public Property.Builder setInstanceId(String instanceId) {
         this.instanceId = instanceId;
         return this;
      }

      public Property.Builder setCategory(String category) {
         this.category = category;
         return this;
      }

      public Property.Builder setUiOptional(Boolean uiOptional) {
         this.uiOptional = uiOptional;
         return this;
      }

      public Property.Builder setLabel(String label) {
         this.label = label;
         return this;
      }

      public Property.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public Property.Builder setType(String type) {
         this.type = type;
         return this;
      }

      public Property.Builder setValue(String value) {
         this.value = value;
         return this;
      }

      public Property build() {
         Property result = new Property();
         result.setClassId(this.classId);
         result.setId(this.id);
         result.setInstanceId(this.instanceId);
         result.setCategory(this.category);
         result.setUiOptional(this.uiOptional);
         result.setLabel(this.label);
         result.setDescription(this.description);
         result.setType(this.type);
         result.setValue(this.value);
         return result;
      }
   }
}
