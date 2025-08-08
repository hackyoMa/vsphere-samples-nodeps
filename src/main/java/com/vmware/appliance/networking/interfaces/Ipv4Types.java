package com.vmware.appliance.networking.interfaces;

import com.vmware.vapi.bindings.ApiEnumeration;
import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface Ipv4Types {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean configurable;
      private Ipv4Types.Mode mode;
      private String address;
      private Long prefix;
      private String defaultGateway;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getConfigurable() {
         return this.configurable;
      }

      public void setConfigurable(boolean configurable) {
         this.configurable = configurable;
      }

      public Ipv4Types.Mode getMode() {
         return this.mode;
      }

      public void setMode(Ipv4Types.Mode mode) {
         this.mode = mode;
      }

      public String getAddress() {
         return this.address;
      }

      public void setAddress(String address) {
         this.address = address;
      }

      public Long getPrefix() {
         return this.prefix;
      }

      public void setPrefix(Long prefix) {
         this.prefix = prefix;
      }

      public String getDefaultGateway() {
         return this.defaultGateway;
      }

      public void setDefaultGateway(String defaultGateway) {
         this.defaultGateway = defaultGateway;
      }

      public StructType _getType() {
         return Ipv4Definitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("configurable", BindingsUtil.toDataValue(this.configurable, this._getType().getField("configurable")));
         structValue.setField("mode", BindingsUtil.toDataValue(this.mode, this._getType().getField("mode")));
         structValue.setField("address", BindingsUtil.toDataValue(this.address, this._getType().getField("address")));
         structValue.setField("prefix", BindingsUtil.toDataValue(this.prefix, this._getType().getField("prefix")));
         structValue.setField("default_gateway", BindingsUtil.toDataValue(this.defaultGateway, this._getType().getField("default_gateway")));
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
         return Ipv4Definitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static Ipv4Types.Info _newInstance(StructValue structValue) {
         return new Ipv4Types.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(Ipv4Definitions.info.getName());
      }

      public static final class Builder {
         private boolean configurable;
         private Ipv4Types.Mode mode;
         private String address;
         private Long prefix;
         private String defaultGateway;

         public Builder(boolean configurable, Ipv4Types.Mode mode) {
            this.configurable = configurable;
            this.mode = mode;
         }

         public Ipv4Types.Info.Builder setAddress(String address) {
            this.address = address;
            return this;
         }

         public Ipv4Types.Info.Builder setPrefix(Long prefix) {
            this.prefix = prefix;
            return this;
         }

         public Ipv4Types.Info.Builder setDefaultGateway(String defaultGateway) {
            this.defaultGateway = defaultGateway;
            return this;
         }

         public Ipv4Types.Info build() {
            Ipv4Types.Info result = new Ipv4Types.Info();
            result.setConfigurable(this.configurable);
            result.setMode(this.mode);
            result.setAddress(this.address);
            result.setPrefix(this.prefix);
            result.setDefaultGateway(this.defaultGateway);
            return result;
         }
      }
   }

   public static final class Config implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Ipv4Types.Mode mode;
      private String address;
      private Long prefix;
      private String defaultGateway;
      protected final StructValue __dynamicStructureFields;

      public Config() {
         this(createEmptyStructValue());
      }

      protected Config(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Ipv4Types.Mode getMode() {
         return this.mode;
      }

      public void setMode(Ipv4Types.Mode mode) {
         this.mode = mode;
      }

      public String getAddress() {
         return this.address;
      }

      public void setAddress(String address) {
         this.address = address;
      }

      public Long getPrefix() {
         return this.prefix;
      }

      public void setPrefix(Long prefix) {
         this.prefix = prefix;
      }

      public String getDefaultGateway() {
         return this.defaultGateway;
      }

      public void setDefaultGateway(String defaultGateway) {
         this.defaultGateway = defaultGateway;
      }

      public StructType _getType() {
         return Ipv4Definitions.config;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("mode", BindingsUtil.toDataValue(this.mode, this._getType().getField("mode")));
         structValue.setField("address", BindingsUtil.toDataValue(this.address, this._getType().getField("address")));
         structValue.setField("prefix", BindingsUtil.toDataValue(this.prefix, this._getType().getField("prefix")));
         structValue.setField("default_gateway", BindingsUtil.toDataValue(this.defaultGateway, this._getType().getField("default_gateway")));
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
         return Ipv4Definitions.config;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static Ipv4Types.Config _newInstance(StructValue structValue) {
         return new Ipv4Types.Config(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(Ipv4Definitions.config.getName());
      }

      public static final class Builder {
         private Ipv4Types.Mode mode;
         private String address;
         private Long prefix;
         private String defaultGateway;

         public Builder(Ipv4Types.Mode mode) {
            this.mode = mode;
         }

         public Ipv4Types.Config.Builder setAddress(String address) {
            this.address = address;
            return this;
         }

         public Ipv4Types.Config.Builder setPrefix(Long prefix) {
            this.prefix = prefix;
            return this;
         }

         public Ipv4Types.Config.Builder setDefaultGateway(String defaultGateway) {
            this.defaultGateway = defaultGateway;
            return this;
         }

         public Ipv4Types.Config build() {
            Ipv4Types.Config result = new Ipv4Types.Config();
            result.setMode(this.mode);
            result.setAddress(this.address);
            result.setPrefix(this.prefix);
            result.setDefaultGateway(this.defaultGateway);
            return result;
         }
      }
   }

   public static final class Mode extends ApiEnumeration<Ipv4Types.Mode> {
      public static final Ipv4Types.Mode DHCP = new Ipv4Types.Mode("DHCP");
      public static final Ipv4Types.Mode STATIC = new Ipv4Types.Mode("STATIC");
      public static final Ipv4Types.Mode UNCONFIGURED = new Ipv4Types.Mode("UNCONFIGURED");
      private static final long serialVersionUID = 1L;
      private static final Ipv4Types.Mode[] $VALUES;
      private static final Map<String, Ipv4Types.Mode> $NAME_TO_VALUE_MAP;

      private Mode() {
         super(Ipv4Types.Mode.Values._UNKNOWN.name());
      }

      private Mode(String name) {
         super(name);
      }

      public static Ipv4Types.Mode[] values() {
         return (Ipv4Types.Mode[])$VALUES.clone();
      }

      public static Ipv4Types.Mode valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            Ipv4Types.Mode predefined = (Ipv4Types.Mode)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new Ipv4Types.Mode(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == Ipv4Types.Mode.Values._UNKNOWN;
      }

      public Ipv4Types.Mode.Values getEnumValue() {
         try {
            return Ipv4Types.Mode.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return Ipv4Types.Mode.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new Ipv4Types.Mode[]{DHCP, STATIC, UNCONFIGURED};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         DHCP,
         STATIC,
         UNCONFIGURED,
         _UNKNOWN;
      }
   }
}
