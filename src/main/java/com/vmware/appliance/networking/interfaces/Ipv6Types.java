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
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface Ipv6Types {
   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean dhcp;
      private boolean autoconf;
      private List<Ipv6Types.AddressInfo> addresses;
      private String defaultGateway;
      private boolean configurable;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getDhcp() {
         return this.dhcp;
      }

      public void setDhcp(boolean dhcp) {
         this.dhcp = dhcp;
      }

      public boolean getAutoconf() {
         return this.autoconf;
      }

      public void setAutoconf(boolean autoconf) {
         this.autoconf = autoconf;
      }

      public List<Ipv6Types.AddressInfo> getAddresses() {
         return this.addresses;
      }

      public void setAddresses(List<Ipv6Types.AddressInfo> addresses) {
         this.addresses = addresses;
      }

      public String getDefaultGateway() {
         return this.defaultGateway;
      }

      public void setDefaultGateway(String defaultGateway) {
         this.defaultGateway = defaultGateway;
      }

      public boolean getConfigurable() {
         return this.configurable;
      }

      public void setConfigurable(boolean configurable) {
         this.configurable = configurable;
      }

      public StructType _getType() {
         return Ipv6Definitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("dhcp", BindingsUtil.toDataValue(this.dhcp, this._getType().getField("dhcp")));
         structValue.setField("autoconf", BindingsUtil.toDataValue(this.autoconf, this._getType().getField("autoconf")));
         structValue.setField("addresses", BindingsUtil.toDataValue(this.addresses, this._getType().getField("addresses")));
         structValue.setField("default_gateway", BindingsUtil.toDataValue(this.defaultGateway, this._getType().getField("default_gateway")));
         structValue.setField("configurable", BindingsUtil.toDataValue(this.configurable, this._getType().getField("configurable")));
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
         return Ipv6Definitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static Ipv6Types.Info _newInstance(StructValue structValue) {
         return new Ipv6Types.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(Ipv6Definitions.info.getName());
      }

      public static final class Builder {
         private boolean dhcp;
         private boolean autoconf;
         private List<Ipv6Types.AddressInfo> addresses;
         private String defaultGateway;
         private boolean configurable;

         public Builder(boolean dhcp, boolean autoconf, List<Ipv6Types.AddressInfo> addresses, String defaultGateway, boolean configurable) {
            this.dhcp = dhcp;
            this.autoconf = autoconf;
            this.addresses = addresses;
            this.defaultGateway = defaultGateway;
            this.configurable = configurable;
         }

         public Ipv6Types.Info build() {
            Ipv6Types.Info result = new Ipv6Types.Info();
            result.setDhcp(this.dhcp);
            result.setAutoconf(this.autoconf);
            result.setAddresses(this.addresses);
            result.setDefaultGateway(this.defaultGateway);
            result.setConfigurable(this.configurable);
            return result;
         }
      }
   }

   public static final class Config implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private boolean dhcp;
      private boolean autoconf;
      private List<Ipv6Types.Address> addresses;
      private String defaultGateway;
      protected final StructValue __dynamicStructureFields;

      public Config() {
         this(createEmptyStructValue());
      }

      protected Config(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public boolean getDhcp() {
         return this.dhcp;
      }

      public void setDhcp(boolean dhcp) {
         this.dhcp = dhcp;
      }

      public boolean getAutoconf() {
         return this.autoconf;
      }

      public void setAutoconf(boolean autoconf) {
         this.autoconf = autoconf;
      }

      public List<Ipv6Types.Address> getAddresses() {
         return this.addresses;
      }

      public void setAddresses(List<Ipv6Types.Address> addresses) {
         this.addresses = addresses;
      }

      public String getDefaultGateway() {
         return this.defaultGateway;
      }

      public void setDefaultGateway(String defaultGateway) {
         this.defaultGateway = defaultGateway;
      }

      public StructType _getType() {
         return Ipv6Definitions.config;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("dhcp", BindingsUtil.toDataValue(this.dhcp, this._getType().getField("dhcp")));
         structValue.setField("autoconf", BindingsUtil.toDataValue(this.autoconf, this._getType().getField("autoconf")));
         structValue.setField("addresses", BindingsUtil.toDataValue(this.addresses, this._getType().getField("addresses")));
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
         return Ipv6Definitions.config;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static Ipv6Types.Config _newInstance(StructValue structValue) {
         return new Ipv6Types.Config(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(Ipv6Definitions.config.getName());
      }

      public static final class Builder {
         private boolean dhcp;
         private boolean autoconf;
         private List<Ipv6Types.Address> addresses;
         private String defaultGateway;

         public Builder(boolean dhcp, boolean autoconf, List<Ipv6Types.Address> addresses, String defaultGateway) {
            this.dhcp = dhcp;
            this.autoconf = autoconf;
            this.addresses = addresses;
            this.defaultGateway = defaultGateway;
         }

         public Ipv6Types.Config build() {
            Ipv6Types.Config result = new Ipv6Types.Config();
            result.setDhcp(this.dhcp);
            result.setAutoconf(this.autoconf);
            result.setAddresses(this.addresses);
            result.setDefaultGateway(this.defaultGateway);
            return result;
         }
      }
   }

   public static final class AddressInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Ipv6Types.Origin origin;
      private Ipv6Types.Status status;
      private String address;
      private long prefix;
      protected final StructValue __dynamicStructureFields;

      public AddressInfo() {
         this(createEmptyStructValue());
      }

      protected AddressInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Ipv6Types.Origin getOrigin() {
         return this.origin;
      }

      public void setOrigin(Ipv6Types.Origin origin) {
         this.origin = origin;
      }

      public Ipv6Types.Status getStatus() {
         return this.status;
      }

      public void setStatus(Ipv6Types.Status status) {
         this.status = status;
      }

      public String getAddress() {
         return this.address;
      }

      public void setAddress(String address) {
         this.address = address;
      }

      public long getPrefix() {
         return this.prefix;
      }

      public void setPrefix(long prefix) {
         this.prefix = prefix;
      }

      public StructType _getType() {
         return Ipv6Definitions.addressInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("origin", BindingsUtil.toDataValue(this.origin, this._getType().getField("origin")));
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("address", BindingsUtil.toDataValue(this.address, this._getType().getField("address")));
         structValue.setField("prefix", BindingsUtil.toDataValue(this.prefix, this._getType().getField("prefix")));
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
         return Ipv6Definitions.addressInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static Ipv6Types.AddressInfo _newInstance(StructValue structValue) {
         return new Ipv6Types.AddressInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(Ipv6Definitions.addressInfo.getName());
      }

      public static final class Builder {
         private Ipv6Types.Origin origin;
         private Ipv6Types.Status status;
         private String address;
         private long prefix;

         public Builder(Ipv6Types.Origin origin, Ipv6Types.Status status, String address, long prefix) {
            this.origin = origin;
            this.status = status;
            this.address = address;
            this.prefix = prefix;
         }

         public Ipv6Types.AddressInfo build() {
            Ipv6Types.AddressInfo result = new Ipv6Types.AddressInfo();
            result.setOrigin(this.origin);
            result.setStatus(this.status);
            result.setAddress(this.address);
            result.setPrefix(this.prefix);
            return result;
         }
      }
   }

   public static final class Address implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String address;
      private long prefix;
      protected final StructValue __dynamicStructureFields;

      public Address() {
         this(createEmptyStructValue());
      }

      protected Address(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getAddress() {
         return this.address;
      }

      public void setAddress(String address) {
         this.address = address;
      }

      public long getPrefix() {
         return this.prefix;
      }

      public void setPrefix(long prefix) {
         this.prefix = prefix;
      }

      public StructType _getType() {
         return Ipv6Definitions.address;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("address", BindingsUtil.toDataValue(this.address, this._getType().getField("address")));
         structValue.setField("prefix", BindingsUtil.toDataValue(this.prefix, this._getType().getField("prefix")));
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
         return Ipv6Definitions.address;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static Ipv6Types.Address _newInstance(StructValue structValue) {
         return new Ipv6Types.Address(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(Ipv6Definitions.address.getName());
      }

      public static final class Builder {
         private String address;
         private long prefix;

         public Builder(String address, long prefix) {
            this.address = address;
            this.prefix = prefix;
         }

         public Ipv6Types.Address build() {
            Ipv6Types.Address result = new Ipv6Types.Address();
            result.setAddress(this.address);
            result.setPrefix(this.prefix);
            return result;
         }
      }
   }

   public static final class Status extends ApiEnumeration<Ipv6Types.Status> {
      public static final Ipv6Types.Status TENTATIVE = new Ipv6Types.Status("TENTATIVE");
      public static final Ipv6Types.Status UNKNOWN = new Ipv6Types.Status("UNKNOWN");
      public static final Ipv6Types.Status INACCESSIBLE = new Ipv6Types.Status("INACCESSIBLE");
      public static final Ipv6Types.Status INVALID = new Ipv6Types.Status("INVALID");
      public static final Ipv6Types.Status DUPLICATE = new Ipv6Types.Status("DUPLICATE");
      public static final Ipv6Types.Status PREFERRED = new Ipv6Types.Status("PREFERRED");
      public static final Ipv6Types.Status DEPRECATED = new Ipv6Types.Status("DEPRECATED");
      public static final Ipv6Types.Status OPTIMISTIC = new Ipv6Types.Status("OPTIMISTIC");
      private static final long serialVersionUID = 1L;
      private static final Ipv6Types.Status[] $VALUES;
      private static final Map<String, Ipv6Types.Status> $NAME_TO_VALUE_MAP;

      private Status() {
         super(Ipv6Types.Status.Values._UNKNOWN.name());
      }

      private Status(String name) {
         super(name);
      }

      public static Ipv6Types.Status[] values() {
         return (Ipv6Types.Status[])$VALUES.clone();
      }

      public static Ipv6Types.Status valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            Ipv6Types.Status predefined = (Ipv6Types.Status)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new Ipv6Types.Status(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == Ipv6Types.Status.Values._UNKNOWN;
      }

      public Ipv6Types.Status.Values getEnumValue() {
         try {
            return Ipv6Types.Status.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return Ipv6Types.Status.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new Ipv6Types.Status[]{TENTATIVE, UNKNOWN, INACCESSIBLE, INVALID, DUPLICATE, PREFERRED, DEPRECATED, OPTIMISTIC};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         TENTATIVE,
         UNKNOWN,
         INACCESSIBLE,
         INVALID,
         DUPLICATE,
         PREFERRED,
         DEPRECATED,
         OPTIMISTIC,
         _UNKNOWN;
      }
   }

   public static final class Origin extends ApiEnumeration<Ipv6Types.Origin> {
      public static final Ipv6Types.Origin DHCP = new Ipv6Types.Origin("DHCP");
      public static final Ipv6Types.Origin RANDOM = new Ipv6Types.Origin("RANDOM");
      public static final Ipv6Types.Origin MANUAL = new Ipv6Types.Origin("MANUAL");
      public static final Ipv6Types.Origin LINKLAYER = new Ipv6Types.Origin("LINKLAYER");
      public static final Ipv6Types.Origin OTHER = new Ipv6Types.Origin("OTHER");
      private static final long serialVersionUID = 1L;
      private static final Ipv6Types.Origin[] $VALUES;
      private static final Map<String, Ipv6Types.Origin> $NAME_TO_VALUE_MAP;

      private Origin() {
         super(Ipv6Types.Origin.Values._UNKNOWN.name());
      }

      private Origin(String name) {
         super(name);
      }

      public static Ipv6Types.Origin[] values() {
         return (Ipv6Types.Origin[])$VALUES.clone();
      }

      public static Ipv6Types.Origin valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            Ipv6Types.Origin predefined = (Ipv6Types.Origin)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new Ipv6Types.Origin(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == Ipv6Types.Origin.Values._UNKNOWN;
      }

      public Ipv6Types.Origin.Values getEnumValue() {
         try {
            return Ipv6Types.Origin.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return Ipv6Types.Origin.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new Ipv6Types.Origin[]{DHCP, RANDOM, MANUAL, LINKLAYER, OTHER};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         DHCP,
         RANDOM,
         MANUAL,
         LINKLAYER,
         OTHER,
         _UNKNOWN;
      }
   }
}
