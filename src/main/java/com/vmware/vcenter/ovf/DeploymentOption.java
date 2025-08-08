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

public final class DeploymentOption implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String key;
   private String label;
   private String description;
   private Boolean defaultChoice;
   protected final StructValue __dynamicStructureFields;

   public DeploymentOption() {
      this(createEmptyStructValue());
   }

   protected DeploymentOption(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String key) {
      this.key = key;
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

   public Boolean getDefaultChoice() {
      return this.defaultChoice;
   }

   public void setDefaultChoice(Boolean defaultChoice) {
      this.defaultChoice = defaultChoice;
   }

   public StructType _getType() {
      return StructDefinitions.deploymentOption;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("key", BindingsUtil.toDataValue(this.key, this._getType().getField("key")));
      structValue.setField("label", BindingsUtil.toDataValue(this.label, this._getType().getField("label")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("default_choice", BindingsUtil.toDataValue(this.defaultChoice, this._getType().getField("default_choice")));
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
      return StructDefinitions.deploymentOption;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DeploymentOption _newInstance(StructValue structValue) {
      return new DeploymentOption(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.deploymentOption.getName());
   }

   public static final class Builder {
      private String key;
      private String label;
      private String description;
      private Boolean defaultChoice;

      public DeploymentOption.Builder setKey(String key) {
         this.key = key;
         return this;
      }

      public DeploymentOption.Builder setLabel(String label) {
         this.label = label;
         return this;
      }

      public DeploymentOption.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public DeploymentOption.Builder setDefaultChoice(Boolean defaultChoice) {
         this.defaultChoice = defaultChoice;
         return this;
      }

      public DeploymentOption build() {
         DeploymentOption result = new DeploymentOption();
         result.setKey(this.key);
         result.setLabel(this.label);
         result.setDescription(this.description);
         result.setDefaultChoice(this.defaultChoice);
         return result;
      }
   }
}
