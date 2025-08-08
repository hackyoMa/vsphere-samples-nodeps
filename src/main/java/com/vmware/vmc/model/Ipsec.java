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

public final class Ipsec implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String featureType;
   private Logging logging;
   private IpsecGlobalConfig global;
   private Boolean enabled;
   private IpsecSites sites;
   private Boolean disableEvent;
   private Long version;
   private String template;
   protected final StructValue __dynamicStructureFields;

   public Ipsec() {
      this(createEmptyStructValue());
   }

   protected Ipsec(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getFeatureType() {
      return this.featureType;
   }

   public void setFeatureType(String featureType) {
      this.featureType = featureType;
   }

   public Logging getLogging() {
      return this.logging;
   }

   public void setLogging(Logging logging) {
      this.logging = logging;
   }

   public IpsecGlobalConfig getGlobal() {
      return this.global;
   }

   public void setGlobal(IpsecGlobalConfig global) {
      this.global = global;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public IpsecSites getSites() {
      return this.sites;
   }

   public void setSites(IpsecSites sites) {
      this.sites = sites;
   }

   public Boolean getDisableEvent() {
      return this.disableEvent;
   }

   public void setDisableEvent(Boolean disableEvent) {
      this.disableEvent = disableEvent;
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

   public StructType _getType() {
      return StructDefinitions.ipsec;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("featureType", BindingsUtil.toDataValue(this.featureType, this._getType().getField("featureType")));
      structValue.setField("logging", BindingsUtil.toDataValue(this.logging, this._getType().getField("logging")));
      structValue.setField("global", BindingsUtil.toDataValue(this.global, this._getType().getField("global")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("sites", BindingsUtil.toDataValue(this.sites, this._getType().getField("sites")));
      structValue.setField("disableEvent", BindingsUtil.toDataValue(this.disableEvent, this._getType().getField("disableEvent")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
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
      return StructDefinitions.ipsec;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Ipsec _newInstance(StructValue structValue) {
      return new Ipsec(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipsec.getName());
   }

   public static final class Builder {
      private String featureType;
      private Logging logging;
      private IpsecGlobalConfig global;
      private Boolean enabled;
      private IpsecSites sites;
      private Boolean disableEvent;
      private Long version;
      private String template;

      public Ipsec.Builder setFeatureType(String featureType) {
         this.featureType = featureType;
         return this;
      }

      public Ipsec.Builder setLogging(Logging logging) {
         this.logging = logging;
         return this;
      }

      public Ipsec.Builder setGlobal(IpsecGlobalConfig global) {
         this.global = global;
         return this;
      }

      public Ipsec.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public Ipsec.Builder setSites(IpsecSites sites) {
         this.sites = sites;
         return this;
      }

      public Ipsec.Builder setDisableEvent(Boolean disableEvent) {
         this.disableEvent = disableEvent;
         return this;
      }

      public Ipsec.Builder setVersion(Long version) {
         this.version = version;
         return this;
      }

      public Ipsec.Builder setTemplate(String template) {
         this.template = template;
         return this;
      }

      public Ipsec build() {
         Ipsec result = new Ipsec();
         result.setFeatureType(this.featureType);
         result.setLogging(this.logging);
         result.setGlobal(this.global);
         result.setEnabled(this.enabled);
         result.setSites(this.sites);
         result.setDisableEvent(this.disableEvent);
         result.setVersion(this.version);
         result.setTemplate(this.template);
         return result;
      }
   }
}
