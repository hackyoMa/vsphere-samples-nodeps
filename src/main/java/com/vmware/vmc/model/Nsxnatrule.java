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

public final class Nsxnatrule implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String vnic;
   private String ruleType;
   private String protocol;
   private String description;
   private Long ruleId;
   private String snatMatchDestinationPort;
   private String originalAddress;
   private String dnatMatchSourceAddress;
   private String dnatMatchSourcePort;
   private String snatMatchDestinationAddress;
   private String originalPort;
   private Boolean loggingEnabled;
   private String translatedAddress;
   private Boolean enabled;
   private String icmpType;
   private String translatedPort;
   private String action;
   private Long ruleTag;
   protected final StructValue __dynamicStructureFields;

   public Nsxnatrule() {
      this(createEmptyStructValue());
   }

   protected Nsxnatrule(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getVnic() {
      return this.vnic;
   }

   public void setVnic(String vnic) {
      this.vnic = vnic;
   }

   public String getRuleType() {
      return this.ruleType;
   }

   public void setRuleType(String ruleType) {
      this.ruleType = ruleType;
   }

   public String getProtocol() {
      return this.protocol;
   }

   public void setProtocol(String protocol) {
      this.protocol = protocol;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public Long getRuleId() {
      return this.ruleId;
   }

   public void setRuleId(Long ruleId) {
      this.ruleId = ruleId;
   }

   public String getSnatMatchDestinationPort() {
      return this.snatMatchDestinationPort;
   }

   public void setSnatMatchDestinationPort(String snatMatchDestinationPort) {
      this.snatMatchDestinationPort = snatMatchDestinationPort;
   }

   public String getOriginalAddress() {
      return this.originalAddress;
   }

   public void setOriginalAddress(String originalAddress) {
      this.originalAddress = originalAddress;
   }

   public String getDnatMatchSourceAddress() {
      return this.dnatMatchSourceAddress;
   }

   public void setDnatMatchSourceAddress(String dnatMatchSourceAddress) {
      this.dnatMatchSourceAddress = dnatMatchSourceAddress;
   }

   public String getDnatMatchSourcePort() {
      return this.dnatMatchSourcePort;
   }

   public void setDnatMatchSourcePort(String dnatMatchSourcePort) {
      this.dnatMatchSourcePort = dnatMatchSourcePort;
   }

   public String getSnatMatchDestinationAddress() {
      return this.snatMatchDestinationAddress;
   }

   public void setSnatMatchDestinationAddress(String snatMatchDestinationAddress) {
      this.snatMatchDestinationAddress = snatMatchDestinationAddress;
   }

   public String getOriginalPort() {
      return this.originalPort;
   }

   public void setOriginalPort(String originalPort) {
      this.originalPort = originalPort;
   }

   public Boolean getLoggingEnabled() {
      return this.loggingEnabled;
   }

   public void setLoggingEnabled(Boolean loggingEnabled) {
      this.loggingEnabled = loggingEnabled;
   }

   public String getTranslatedAddress() {
      return this.translatedAddress;
   }

   public void setTranslatedAddress(String translatedAddress) {
      this.translatedAddress = translatedAddress;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public String getIcmpType() {
      return this.icmpType;
   }

   public void setIcmpType(String icmpType) {
      this.icmpType = icmpType;
   }

   public String getTranslatedPort() {
      return this.translatedPort;
   }

   public void setTranslatedPort(String translatedPort) {
      this.translatedPort = translatedPort;
   }

   public String getAction() {
      return this.action;
   }

   public void setAction(String action) {
      this.action = action;
   }

   public Long getRuleTag() {
      return this.ruleTag;
   }

   public void setRuleTag(Long ruleTag) {
      this.ruleTag = ruleTag;
   }

   public StructType _getType() {
      return StructDefinitions.nsxnatrule;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("vnic", BindingsUtil.toDataValue(this.vnic, this._getType().getField("vnic")));
      structValue.setField("ruleType", BindingsUtil.toDataValue(this.ruleType, this._getType().getField("ruleType")));
      structValue.setField("protocol", BindingsUtil.toDataValue(this.protocol, this._getType().getField("protocol")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("ruleId", BindingsUtil.toDataValue(this.ruleId, this._getType().getField("ruleId")));
      structValue.setField("snatMatchDestinationPort", BindingsUtil.toDataValue(this.snatMatchDestinationPort, this._getType().getField("snatMatchDestinationPort")));
      structValue.setField("originalAddress", BindingsUtil.toDataValue(this.originalAddress, this._getType().getField("originalAddress")));
      structValue.setField("dnatMatchSourceAddress", BindingsUtil.toDataValue(this.dnatMatchSourceAddress, this._getType().getField("dnatMatchSourceAddress")));
      structValue.setField("dnatMatchSourcePort", BindingsUtil.toDataValue(this.dnatMatchSourcePort, this._getType().getField("dnatMatchSourcePort")));
      structValue.setField("snatMatchDestinationAddress", BindingsUtil.toDataValue(this.snatMatchDestinationAddress, this._getType().getField("snatMatchDestinationAddress")));
      structValue.setField("originalPort", BindingsUtil.toDataValue(this.originalPort, this._getType().getField("originalPort")));
      structValue.setField("loggingEnabled", BindingsUtil.toDataValue(this.loggingEnabled, this._getType().getField("loggingEnabled")));
      structValue.setField("translatedAddress", BindingsUtil.toDataValue(this.translatedAddress, this._getType().getField("translatedAddress")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("icmpType", BindingsUtil.toDataValue(this.icmpType, this._getType().getField("icmpType")));
      structValue.setField("translatedPort", BindingsUtil.toDataValue(this.translatedPort, this._getType().getField("translatedPort")));
      structValue.setField("action", BindingsUtil.toDataValue(this.action, this._getType().getField("action")));
      structValue.setField("ruleTag", BindingsUtil.toDataValue(this.ruleTag, this._getType().getField("ruleTag")));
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
      return StructDefinitions.nsxnatrule;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Nsxnatrule _newInstance(StructValue structValue) {
      return new Nsxnatrule(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.nsxnatrule.getName());
   }

   public static final class Builder {
      private String vnic;
      private String ruleType;
      private String protocol;
      private String description;
      private Long ruleId;
      private String snatMatchDestinationPort;
      private String originalAddress;
      private String dnatMatchSourceAddress;
      private String dnatMatchSourcePort;
      private String snatMatchDestinationAddress;
      private String originalPort;
      private Boolean loggingEnabled;
      private String translatedAddress;
      private Boolean enabled;
      private String icmpType;
      private String translatedPort;
      private String action;
      private Long ruleTag;

      public Nsxnatrule.Builder setVnic(String vnic) {
         this.vnic = vnic;
         return this;
      }

      public Nsxnatrule.Builder setRuleType(String ruleType) {
         this.ruleType = ruleType;
         return this;
      }

      public Nsxnatrule.Builder setProtocol(String protocol) {
         this.protocol = protocol;
         return this;
      }

      public Nsxnatrule.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public Nsxnatrule.Builder setRuleId(Long ruleId) {
         this.ruleId = ruleId;
         return this;
      }

      public Nsxnatrule.Builder setSnatMatchDestinationPort(String snatMatchDestinationPort) {
         this.snatMatchDestinationPort = snatMatchDestinationPort;
         return this;
      }

      public Nsxnatrule.Builder setOriginalAddress(String originalAddress) {
         this.originalAddress = originalAddress;
         return this;
      }

      public Nsxnatrule.Builder setDnatMatchSourceAddress(String dnatMatchSourceAddress) {
         this.dnatMatchSourceAddress = dnatMatchSourceAddress;
         return this;
      }

      public Nsxnatrule.Builder setDnatMatchSourcePort(String dnatMatchSourcePort) {
         this.dnatMatchSourcePort = dnatMatchSourcePort;
         return this;
      }

      public Nsxnatrule.Builder setSnatMatchDestinationAddress(String snatMatchDestinationAddress) {
         this.snatMatchDestinationAddress = snatMatchDestinationAddress;
         return this;
      }

      public Nsxnatrule.Builder setOriginalPort(String originalPort) {
         this.originalPort = originalPort;
         return this;
      }

      public Nsxnatrule.Builder setLoggingEnabled(Boolean loggingEnabled) {
         this.loggingEnabled = loggingEnabled;
         return this;
      }

      public Nsxnatrule.Builder setTranslatedAddress(String translatedAddress) {
         this.translatedAddress = translatedAddress;
         return this;
      }

      public Nsxnatrule.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public Nsxnatrule.Builder setIcmpType(String icmpType) {
         this.icmpType = icmpType;
         return this;
      }

      public Nsxnatrule.Builder setTranslatedPort(String translatedPort) {
         this.translatedPort = translatedPort;
         return this;
      }

      public Nsxnatrule.Builder setAction(String action) {
         this.action = action;
         return this;
      }

      public Nsxnatrule.Builder setRuleTag(Long ruleTag) {
         this.ruleTag = ruleTag;
         return this;
      }

      public Nsxnatrule build() {
         Nsxnatrule result = new Nsxnatrule();
         result.setVnic(this.vnic);
         result.setRuleType(this.ruleType);
         result.setProtocol(this.protocol);
         result.setDescription(this.description);
         result.setRuleId(this.ruleId);
         result.setSnatMatchDestinationPort(this.snatMatchDestinationPort);
         result.setOriginalAddress(this.originalAddress);
         result.setDnatMatchSourceAddress(this.dnatMatchSourceAddress);
         result.setDnatMatchSourcePort(this.dnatMatchSourcePort);
         result.setSnatMatchDestinationAddress(this.snatMatchDestinationAddress);
         result.setOriginalPort(this.originalPort);
         result.setLoggingEnabled(this.loggingEnabled);
         result.setTranslatedAddress(this.translatedAddress);
         result.setEnabled(this.enabled);
         result.setIcmpType(this.icmpType);
         result.setTranslatedPort(this.translatedPort);
         result.setAction(this.action);
         result.setRuleTag(this.ruleTag);
         return result;
      }
   }
}
