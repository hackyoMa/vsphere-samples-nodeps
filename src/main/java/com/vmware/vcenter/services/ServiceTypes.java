package com.vmware.vcenter.services;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import com.vmware.vapi.std.LocalizableMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ServiceTypes {
   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ServiceTypes.StartupType startupType;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ServiceTypes.StartupType getStartupType() {
         return this.startupType;
      }

      public void setStartupType(ServiceTypes.StartupType startupType) {
         this.startupType = startupType;
      }

      public StructType _getType() {
         return ServiceDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("startup_type", BindingsUtil.toDataValue(this.startupType, this._getType().getField("startup_type")));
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
         return ServiceDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ServiceTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new ServiceTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ServiceDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private ServiceTypes.StartupType startupType;

         public ServiceTypes.UpdateSpec.Builder setStartupType(ServiceTypes.StartupType startupType) {
            this.startupType = startupType;
            return this;
         }

         public ServiceTypes.UpdateSpec build() {
            ServiceTypes.UpdateSpec result = new ServiceTypes.UpdateSpec();
            result.setStartupType(this.startupType);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String nameKey;
      private String descriptionKey;
      private ServiceTypes.StartupType startupType;
      private ServiceTypes.State state;
      private ServiceTypes.Health health;
      private List<LocalizableMessage> healthMessages;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getNameKey() {
         return this.nameKey;
      }

      public void setNameKey(String nameKey) {
         this.nameKey = nameKey;
      }

      public String getDescriptionKey() {
         return this.descriptionKey;
      }

      public void setDescriptionKey(String descriptionKey) {
         this.descriptionKey = descriptionKey;
      }

      public ServiceTypes.StartupType getStartupType() {
         return this.startupType;
      }

      public void setStartupType(ServiceTypes.StartupType startupType) {
         this.startupType = startupType;
      }

      public ServiceTypes.State getState() {
         return this.state;
      }

      public void setState(ServiceTypes.State state) {
         this.state = state;
      }

      public ServiceTypes.Health getHealth() {
         return this.health;
      }

      public void setHealth(ServiceTypes.Health health) {
         this.health = health;
      }

      public List<LocalizableMessage> getHealthMessages() {
         return this.healthMessages;
      }

      public void setHealthMessages(List<LocalizableMessage> healthMessages) {
         this.healthMessages = healthMessages;
      }

      public StructType _getType() {
         return ServiceDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name_key", BindingsUtil.toDataValue(this.nameKey, this._getType().getField("name_key")));
         structValue.setField("description_key", BindingsUtil.toDataValue(this.descriptionKey, this._getType().getField("description_key")));
         structValue.setField("startup_type", BindingsUtil.toDataValue(this.startupType, this._getType().getField("startup_type")));
         structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
         structValue.setField("health", BindingsUtil.toDataValue(this.health, this._getType().getField("health")));
         structValue.setField("health_messages", BindingsUtil.toDataValue(this.healthMessages, this._getType().getField("health_messages")));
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
         return ServiceDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ServiceTypes.Info _newInstance(StructValue structValue) {
         return new ServiceTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ServiceDefinitions.info.getName());
      }

      public static final class Builder {
         private String nameKey;
         private String descriptionKey;
         private ServiceTypes.StartupType startupType;
         private ServiceTypes.State state;
         private ServiceTypes.Health health;
         private List<LocalizableMessage> healthMessages;

         public Builder(String nameKey, String descriptionKey, ServiceTypes.StartupType startupType, ServiceTypes.State state) {
            this.nameKey = nameKey;
            this.descriptionKey = descriptionKey;
            this.startupType = startupType;
            this.state = state;
         }

         public ServiceTypes.Info.Builder setHealth(ServiceTypes.Health health) {
            this.health = health;
            return this;
         }

         public ServiceTypes.Info.Builder setHealthMessages(List<LocalizableMessage> healthMessages) {
            this.healthMessages = healthMessages;
            return this;
         }

         public ServiceTypes.Info build() {
            ServiceTypes.Info result = new ServiceTypes.Info();
            result.setNameKey(this.nameKey);
            result.setDescriptionKey(this.descriptionKey);
            result.setStartupType(this.startupType);
            result.setState(this.state);
            result.setHealth(this.health);
            result.setHealthMessages(this.healthMessages);
            return result;
         }
      }
   }

   public static final class Health extends ApiEnumeration<ServiceTypes.Health> {
      public static final ServiceTypes.Health DEGRADED = new ServiceTypes.Health("DEGRADED");
      public static final ServiceTypes.Health HEALTHY = new ServiceTypes.Health("HEALTHY");
      public static final ServiceTypes.Health HEALTHY_WITH_WARNINGS = new ServiceTypes.Health("HEALTHY_WITH_WARNINGS");
      private static final long serialVersionUID = 1L;
      private static final ServiceTypes.Health[] $VALUES;
      private static final Map<String, ServiceTypes.Health> $NAME_TO_VALUE_MAP;

      private Health() {
         super(ServiceTypes.Health.Values._UNKNOWN.name());
      }

      private Health(String name) {
         super(name);
      }

      public static ServiceTypes.Health[] values() {
         return (ServiceTypes.Health[])$VALUES.clone();
      }

      public static ServiceTypes.Health valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ServiceTypes.Health predefined = (ServiceTypes.Health)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ServiceTypes.Health(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ServiceTypes.Health.Values._UNKNOWN;
      }

      public ServiceTypes.Health.Values getEnumValue() {
         try {
            return ServiceTypes.Health.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ServiceTypes.Health.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ServiceTypes.Health[]{DEGRADED, HEALTHY, HEALTHY_WITH_WARNINGS};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         DEGRADED,
         HEALTHY,
         HEALTHY_WITH_WARNINGS,
         _UNKNOWN;
      }
   }

   public static final class State extends ApiEnumeration<ServiceTypes.State> {
      public static final ServiceTypes.State STARTING = new ServiceTypes.State("STARTING");
      public static final ServiceTypes.State STOPPING = new ServiceTypes.State("STOPPING");
      public static final ServiceTypes.State STARTED = new ServiceTypes.State("STARTED");
      public static final ServiceTypes.State STOPPED = new ServiceTypes.State("STOPPED");
      private static final long serialVersionUID = 1L;
      private static final ServiceTypes.State[] $VALUES;
      private static final Map<String, ServiceTypes.State> $NAME_TO_VALUE_MAP;

      private State() {
         super(ServiceTypes.State.Values._UNKNOWN.name());
      }

      private State(String name) {
         super(name);
      }

      public static ServiceTypes.State[] values() {
         return (ServiceTypes.State[])$VALUES.clone();
      }

      public static ServiceTypes.State valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ServiceTypes.State predefined = (ServiceTypes.State)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ServiceTypes.State(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ServiceTypes.State.Values._UNKNOWN;
      }

      public ServiceTypes.State.Values getEnumValue() {
         try {
            return ServiceTypes.State.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ServiceTypes.State.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ServiceTypes.State[]{STARTING, STOPPING, STARTED, STOPPED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         STARTING,
         STOPPING,
         STARTED,
         STOPPED,
         _UNKNOWN;
      }
   }

   public static final class StartupType extends ApiEnumeration<ServiceTypes.StartupType> {
      public static final ServiceTypes.StartupType MANUAL = new ServiceTypes.StartupType("MANUAL");
      public static final ServiceTypes.StartupType AUTOMATIC = new ServiceTypes.StartupType("AUTOMATIC");
      public static final ServiceTypes.StartupType DISABLED = new ServiceTypes.StartupType("DISABLED");
      private static final long serialVersionUID = 1L;
      private static final ServiceTypes.StartupType[] $VALUES;
      private static final Map<String, ServiceTypes.StartupType> $NAME_TO_VALUE_MAP;

      private StartupType() {
         super(ServiceTypes.StartupType.Values._UNKNOWN.name());
      }

      private StartupType(String name) {
         super(name);
      }

      public static ServiceTypes.StartupType[] values() {
         return (ServiceTypes.StartupType[])$VALUES.clone();
      }

      public static ServiceTypes.StartupType valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ServiceTypes.StartupType predefined = (ServiceTypes.StartupType)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ServiceTypes.StartupType(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ServiceTypes.StartupType.Values._UNKNOWN;
      }

      public ServiceTypes.StartupType.Values getEnumValue() {
         try {
            return ServiceTypes.StartupType.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ServiceTypes.StartupType.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ServiceTypes.StartupType[]{MANUAL, AUTOMATIC, DISABLED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         MANUAL,
         AUTOMATIC,
         DISABLED,
         _UNKNOWN;
      }
   }
}
