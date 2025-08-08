package com.vmware.vmc.model;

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

public final class Nat implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private NatRules rules;
   private String featureType;
   private Long version;
   private Boolean enabled;
   private String template;
   protected final StructValue __dynamicStructureFields;

   public Nat() {
      this(createEmptyStructValue());
   }

   protected Nat(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public NatRules getRules() {
      return this.rules;
   }

   public void setRules(NatRules rules) {
      this.rules = rules;
   }

   public String getFeatureType() {
      return this.featureType;
   }

   public void setFeatureType(String featureType) {
      this.featureType = featureType;
   }

   public Long getVersion() {
      return this.version;
   }

   public void setVersion(Long version) {
      this.version = version;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public String getTemplate() {
      return this.template;
   }

   public void setTemplate(String template) {
      this.template = template;
   }

   public StructType _getType() {
      return StructDefinitions.nat;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("rules", BindingsUtil.toDataValue(this.rules, this._getType().getField("rules")));
      structValue.setField("featureType", BindingsUtil.toDataValue(this.featureType, this._getType().getField("featureType")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("template", BindingsUtil.toDataValue(this.template, this._getType().getField("template")));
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
      return StructDefinitions.nat;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Nat _newInstance(StructValue structValue) {
      return new Nat(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.nat.getName());
   }

   public static final class Builder {
      private NatRules rules;
      private String featureType;
      private Long version;
      private Boolean enabled;
      private String template;

      public Nat.Builder setRules(NatRules rules) {
         this.rules = rules;
         return this;
      }

      public Nat.Builder setFeatureType(String featureType) {
         this.featureType = featureType;
         return this;
      }

      public Nat.Builder setVersion(Long version) {
         this.version = version;
         return this;
      }

      public Nat.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public Nat.Builder setTemplate(String template) {
         this.template = template;
         return this;
      }

      public Nat build() {
         Nat result = new Nat();
         result.setRules(this.rules);
         result.setFeatureType(this.featureType);
         result.setVersion(this.version);
         result.setEnabled(this.enabled);
         result.setTemplate(this.template);
         return result;
      }
   }
}
