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

public final class FirewallConfig implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private FirewallRules firewallRules;
   private String featureType;
   private Long version;
   private String template;
   private FirewallGlobalConfig globalConfig;
   private Boolean enabled;
   private FirewallDefaultPolicy defaultPolicy;
   protected final StructValue __dynamicStructureFields;

   public FirewallConfig() {
      this(createEmptyStructValue());
   }

   protected FirewallConfig(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public FirewallRules getFirewallRules() {
      return this.firewallRules;
   }

   public void setFirewallRules(FirewallRules firewallRules) {
      this.firewallRules = firewallRules;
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

   public String getTemplate() {
      return this.template;
   }

   public void setTemplate(String template) {
      this.template = template;
   }

   public FirewallGlobalConfig getGlobalConfig() {
      return this.globalConfig;
   }

   public void setGlobalConfig(FirewallGlobalConfig globalConfig) {
      this.globalConfig = globalConfig;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public FirewallDefaultPolicy getDefaultPolicy() {
      return this.defaultPolicy;
   }

   public void setDefaultPolicy(FirewallDefaultPolicy defaultPolicy) {
      this.defaultPolicy = defaultPolicy;
   }

   public StructType _getType() {
      return StructDefinitions.firewallConfig;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("firewallRules", BindingsUtil.toDataValue(this.firewallRules, this._getType().getField("firewallRules")));
      structValue.setField("featureType", BindingsUtil.toDataValue(this.featureType, this._getType().getField("featureType")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("template", BindingsUtil.toDataValue(this.template, this._getType().getField("template")));
      structValue.setField("globalConfig", BindingsUtil.toDataValue(this.globalConfig, this._getType().getField("globalConfig")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("defaultPolicy", BindingsUtil.toDataValue(this.defaultPolicy, this._getType().getField("defaultPolicy")));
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
      return StructDefinitions.firewallConfig;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static FirewallConfig _newInstance(StructValue structValue) {
      return new FirewallConfig(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.firewallConfig.getName());
   }

   public static final class Builder {
      private FirewallRules firewallRules;
      private String featureType;
      private Long version;
      private String template;
      private FirewallGlobalConfig globalConfig;
      private Boolean enabled;
      private FirewallDefaultPolicy defaultPolicy;

      public FirewallConfig.Builder setFirewallRules(FirewallRules firewallRules) {
         this.firewallRules = firewallRules;
         return this;
      }

      public FirewallConfig.Builder setFeatureType(String featureType) {
         this.featureType = featureType;
         return this;
      }

      public FirewallConfig.Builder setVersion(Long version) {
         this.version = version;
         return this;
      }

      public FirewallConfig.Builder setTemplate(String template) {
         this.template = template;
         return this;
      }

      public FirewallConfig.Builder setGlobalConfig(FirewallGlobalConfig globalConfig) {
         this.globalConfig = globalConfig;
         return this;
      }

      public FirewallConfig.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public FirewallConfig.Builder setDefaultPolicy(FirewallDefaultPolicy defaultPolicy) {
         this.defaultPolicy = defaultPolicy;
         return this;
      }

      public FirewallConfig build() {
         FirewallConfig result = new FirewallConfig();
         result.setFirewallRules(this.firewallRules);
         result.setFeatureType(this.featureType);
         result.setVersion(this.version);
         result.setTemplate(this.template);
         result.setGlobalConfig(this.globalConfig);
         result.setEnabled(this.enabled);
         result.setDefaultPolicy(this.defaultPolicy);
         return result;
      }
   }
}
