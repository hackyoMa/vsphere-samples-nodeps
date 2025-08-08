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

public final class DnsConfig implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String featureType;
   private Logging logging;
   private Boolean enabled;
   private DnsViews dnsViews;
   private DnsListeners listeners;
   private Long version;
   private String template;
   private Long cacheSize;
   private IpAddresses dnsServers;
   protected final StructValue __dynamicStructureFields;

   public DnsConfig() {
      this(createEmptyStructValue());
   }

   protected DnsConfig(StructValue __dynamicStructureFields) {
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

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public DnsViews getDnsViews() {
      return this.dnsViews;
   }

   public void setDnsViews(DnsViews dnsViews) {
      this.dnsViews = dnsViews;
   }

   public DnsListeners getListeners() {
      return this.listeners;
   }

   public void setListeners(DnsListeners listeners) {
      this.listeners = listeners;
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

   public Long getCacheSize() {
      return this.cacheSize;
   }

   public void setCacheSize(Long cacheSize) {
      this.cacheSize = cacheSize;
   }

   public IpAddresses getDnsServers() {
      return this.dnsServers;
   }

   public void setDnsServers(IpAddresses dnsServers) {
      this.dnsServers = dnsServers;
   }

   public StructType _getType() {
      return StructDefinitions.dnsConfig;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("featureType", BindingsUtil.toDataValue(this.featureType, this._getType().getField("featureType")));
      structValue.setField("logging", BindingsUtil.toDataValue(this.logging, this._getType().getField("logging")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("dnsViews", BindingsUtil.toDataValue(this.dnsViews, this._getType().getField("dnsViews")));
      structValue.setField("listeners", BindingsUtil.toDataValue(this.listeners, this._getType().getField("listeners")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("template", BindingsUtil.toDataValue(this.template, this._getType().getField("template")));
      structValue.setField("cacheSize", BindingsUtil.toDataValue(this.cacheSize, this._getType().getField("cacheSize")));
      structValue.setField("dnsServers", BindingsUtil.toDataValue(this.dnsServers, this._getType().getField("dnsServers")));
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
      return StructDefinitions.dnsConfig;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static DnsConfig _newInstance(StructValue structValue) {
      return new DnsConfig(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.dnsConfig.getName());
   }

   public static final class Builder {
      private String featureType;
      private Logging logging;
      private Boolean enabled;
      private DnsViews dnsViews;
      private DnsListeners listeners;
      private Long version;
      private String template;
      private Long cacheSize;
      private IpAddresses dnsServers;

      public DnsConfig.Builder setFeatureType(String featureType) {
         this.featureType = featureType;
         return this;
      }

      public DnsConfig.Builder setLogging(Logging logging) {
         this.logging = logging;
         return this;
      }

      public DnsConfig.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public DnsConfig.Builder setDnsViews(DnsViews dnsViews) {
         this.dnsViews = dnsViews;
         return this;
      }

      public DnsConfig.Builder setListeners(DnsListeners listeners) {
         this.listeners = listeners;
         return this;
      }

      public DnsConfig.Builder setVersion(Long version) {
         this.version = version;
         return this;
      }

      public DnsConfig.Builder setTemplate(String template) {
         this.template = template;
         return this;
      }

      public DnsConfig.Builder setCacheSize(Long cacheSize) {
         this.cacheSize = cacheSize;
         return this;
      }

      public DnsConfig.Builder setDnsServers(IpAddresses dnsServers) {
         this.dnsServers = dnsServers;
         return this;
      }

      public DnsConfig build() {
         DnsConfig result = new DnsConfig();
         result.setFeatureType(this.featureType);
         result.setLogging(this.logging);
         result.setEnabled(this.enabled);
         result.setDnsViews(this.dnsViews);
         result.setListeners(this.listeners);
         result.setVersion(this.version);
         result.setTemplate(this.template);
         result.setCacheSize(this.cacheSize);
         result.setDnsServers(this.dnsServers);
         return result;
      }
   }
}
