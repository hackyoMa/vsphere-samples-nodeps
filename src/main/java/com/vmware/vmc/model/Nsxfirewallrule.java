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

public final class Nsxfirewallrule implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String ruleType;
   private String description;
   private Long ruleId;
   private Boolean matchTranslated;
   private Boolean invalidApplication;
   private String direction;
   private FirewallRuleStats statistics;
   private String name;
   private Boolean invalidSource;
   private Boolean loggingEnabled;
   private AddressFWSourceDestination destination;
   private Boolean enabled;
   private Application application;
   private AddressFWSourceDestination source;
   private String action;
   private Boolean invalidDestination;
   private Long ruleTag;
   protected final StructValue __dynamicStructureFields;

   public Nsxfirewallrule() {
      this(createEmptyStructValue());
   }

   protected Nsxfirewallrule(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getRuleType() {
      return this.ruleType;
   }

   public void setRuleType(String ruleType) {
      this.ruleType = ruleType;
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

   public Boolean getMatchTranslated() {
      return this.matchTranslated;
   }

   public void setMatchTranslated(Boolean matchTranslated) {
      this.matchTranslated = matchTranslated;
   }

   public Boolean getInvalidApplication() {
      return this.invalidApplication;
   }

   public void setInvalidApplication(Boolean invalidApplication) {
      this.invalidApplication = invalidApplication;
   }

   public String getDirection() {
      return this.direction;
   }

   public void setDirection(String direction) {
      this.direction = direction;
   }

   public FirewallRuleStats getStatistics() {
      return this.statistics;
   }

   public void setStatistics(FirewallRuleStats statistics) {
      this.statistics = statistics;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Boolean getInvalidSource() {
      return this.invalidSource;
   }

   public void setInvalidSource(Boolean invalidSource) {
      this.invalidSource = invalidSource;
   }

   public Boolean getLoggingEnabled() {
      return this.loggingEnabled;
   }

   public void setLoggingEnabled(Boolean loggingEnabled) {
      this.loggingEnabled = loggingEnabled;
   }

   public AddressFWSourceDestination getDestination() {
      return this.destination;
   }

   public void setDestination(AddressFWSourceDestination destination) {
      this.destination = destination;
   }

   public Boolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean enabled) {
      this.enabled = enabled;
   }

   public Application getApplication() {
      return this.application;
   }

   public void setApplication(Application application) {
      this.application = application;
   }

   public AddressFWSourceDestination getSource() {
      return this.source;
   }

   public void setSource(AddressFWSourceDestination source) {
      this.source = source;
   }

   public String getAction() {
      return this.action;
   }

   public void setAction(String action) {
      this.action = action;
   }

   public Boolean getInvalidDestination() {
      return this.invalidDestination;
   }

   public void setInvalidDestination(Boolean invalidDestination) {
      this.invalidDestination = invalidDestination;
   }

   public Long getRuleTag() {
      return this.ruleTag;
   }

   public void setRuleTag(Long ruleTag) {
      this.ruleTag = ruleTag;
   }

   public StructType _getType() {
      return StructDefinitions.nsxfirewallrule;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("ruleType", BindingsUtil.toDataValue(this.ruleType, this._getType().getField("ruleType")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("ruleId", BindingsUtil.toDataValue(this.ruleId, this._getType().getField("ruleId")));
      structValue.setField("matchTranslated", BindingsUtil.toDataValue(this.matchTranslated, this._getType().getField("matchTranslated")));
      structValue.setField("invalidApplication", BindingsUtil.toDataValue(this.invalidApplication, this._getType().getField("invalidApplication")));
      structValue.setField("direction", BindingsUtil.toDataValue(this.direction, this._getType().getField("direction")));
      structValue.setField("statistics", BindingsUtil.toDataValue(this.statistics, this._getType().getField("statistics")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("invalidSource", BindingsUtil.toDataValue(this.invalidSource, this._getType().getField("invalidSource")));
      structValue.setField("loggingEnabled", BindingsUtil.toDataValue(this.loggingEnabled, this._getType().getField("loggingEnabled")));
      structValue.setField("destination", BindingsUtil.toDataValue(this.destination, this._getType().getField("destination")));
      structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
      structValue.setField("application", BindingsUtil.toDataValue(this.application, this._getType().getField("application")));
      structValue.setField("source", BindingsUtil.toDataValue(this.source, this._getType().getField("source")));
      structValue.setField("action", BindingsUtil.toDataValue(this.action, this._getType().getField("action")));
      structValue.setField("invalidDestination", BindingsUtil.toDataValue(this.invalidDestination, this._getType().getField("invalidDestination")));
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
      return StructDefinitions.nsxfirewallrule;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Nsxfirewallrule _newInstance(StructValue structValue) {
      return new Nsxfirewallrule(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.nsxfirewallrule.getName());
   }

   public static final class Builder {
      private String ruleType;
      private String description;
      private Long ruleId;
      private Boolean matchTranslated;
      private Boolean invalidApplication;
      private String direction;
      private FirewallRuleStats statistics;
      private String name;
      private Boolean invalidSource;
      private Boolean loggingEnabled;
      private AddressFWSourceDestination destination;
      private Boolean enabled;
      private Application application;
      private AddressFWSourceDestination source;
      private String action;
      private Boolean invalidDestination;
      private Long ruleTag;

      public Nsxfirewallrule.Builder setRuleType(String ruleType) {
         this.ruleType = ruleType;
         return this;
      }

      public Nsxfirewallrule.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public Nsxfirewallrule.Builder setRuleId(Long ruleId) {
         this.ruleId = ruleId;
         return this;
      }

      public Nsxfirewallrule.Builder setMatchTranslated(Boolean matchTranslated) {
         this.matchTranslated = matchTranslated;
         return this;
      }

      public Nsxfirewallrule.Builder setInvalidApplication(Boolean invalidApplication) {
         this.invalidApplication = invalidApplication;
         return this;
      }

      public Nsxfirewallrule.Builder setDirection(String direction) {
         this.direction = direction;
         return this;
      }

      public Nsxfirewallrule.Builder setStatistics(FirewallRuleStats statistics) {
         this.statistics = statistics;
         return this;
      }

      public Nsxfirewallrule.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public Nsxfirewallrule.Builder setInvalidSource(Boolean invalidSource) {
         this.invalidSource = invalidSource;
         return this;
      }

      public Nsxfirewallrule.Builder setLoggingEnabled(Boolean loggingEnabled) {
         this.loggingEnabled = loggingEnabled;
         return this;
      }

      public Nsxfirewallrule.Builder setDestination(AddressFWSourceDestination destination) {
         this.destination = destination;
         return this;
      }

      public Nsxfirewallrule.Builder setEnabled(Boolean enabled) {
         this.enabled = enabled;
         return this;
      }

      public Nsxfirewallrule.Builder setApplication(Application application) {
         this.application = application;
         return this;
      }

      public Nsxfirewallrule.Builder setSource(AddressFWSourceDestination source) {
         this.source = source;
         return this;
      }

      public Nsxfirewallrule.Builder setAction(String action) {
         this.action = action;
         return this;
      }

      public Nsxfirewallrule.Builder setInvalidDestination(Boolean invalidDestination) {
         this.invalidDestination = invalidDestination;
         return this;
      }

      public Nsxfirewallrule.Builder setRuleTag(Long ruleTag) {
         this.ruleTag = ruleTag;
         return this;
      }

      public Nsxfirewallrule build() {
         Nsxfirewallrule result = new Nsxfirewallrule();
         result.setRuleType(this.ruleType);
         result.setDescription(this.description);
         result.setRuleId(this.ruleId);
         result.setMatchTranslated(this.matchTranslated);
         result.setInvalidApplication(this.invalidApplication);
         result.setDirection(this.direction);
         result.setStatistics(this.statistics);
         result.setName(this.name);
         result.setInvalidSource(this.invalidSource);
         result.setLoggingEnabled(this.loggingEnabled);
         result.setDestination(this.destination);
         result.setEnabled(this.enabled);
         result.setApplication(this.application);
         result.setSource(this.source);
         result.setAction(this.action);
         result.setInvalidDestination(this.invalidDestination);
         result.setRuleTag(this.ruleTag);
         return result;
      }
   }
}
