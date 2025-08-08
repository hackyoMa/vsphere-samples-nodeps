package com.vmware.appliance;

import com.vmware.appliance.networking.InterfacesTypes;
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

public interface NetworkingTypes {
   public static final class UpdateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Boolean ipv6Enabled;
      protected final StructValue __dynamicStructureFields;

      public UpdateSpec() {
         this(createEmptyStructValue());
      }

      protected UpdateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Boolean getIpv6Enabled() {
         return this.ipv6Enabled;
      }

      public void setIpv6Enabled(Boolean ipv6Enabled) {
         this.ipv6Enabled = ipv6Enabled;
      }

      public StructType _getType() {
         return NetworkingDefinitions.updateSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("ipv6_enabled", BindingsUtil.toDataValue(this.ipv6Enabled, this._getType().getField("ipv6_enabled")));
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
         return NetworkingDefinitions.updateSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NetworkingTypes.UpdateSpec _newInstance(StructValue structValue) {
         return new NetworkingTypes.UpdateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NetworkingDefinitions.updateSpec.getName());
      }

      public static final class Builder {
         private Boolean ipv6Enabled;

         public NetworkingTypes.UpdateSpec.Builder setIpv6Enabled(Boolean ipv6Enabled) {
            this.ipv6Enabled = ipv6Enabled;
            return this;
         }

         public NetworkingTypes.UpdateSpec build() {
            NetworkingTypes.UpdateSpec result = new NetworkingTypes.UpdateSpec();
            result.setIpv6Enabled(this.ipv6Enabled);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private NetworkingTypes.DNSInfo dns;
      private Map<String, InterfacesTypes.InterfaceInfo> interfaces;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public NetworkingTypes.DNSInfo getDns() {
         return this.dns;
      }

      public void setDns(NetworkingTypes.DNSInfo dns) {
         this.dns = dns;
      }

      public Map<String, InterfacesTypes.InterfaceInfo> getInterfaces() {
         return this.interfaces;
      }

      public void setInterfaces(Map<String, InterfacesTypes.InterfaceInfo> interfaces) {
         this.interfaces = interfaces;
      }

      public StructType _getType() {
         return NetworkingDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("dns", BindingsUtil.toDataValue(this.dns, this._getType().getField("dns")));
         structValue.setField("interfaces", BindingsUtil.toDataValue(this.interfaces, this._getType().getField("interfaces")));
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
         return NetworkingDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NetworkingTypes.Info _newInstance(StructValue structValue) {
         return new NetworkingTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NetworkingDefinitions.info.getName());
      }

      public static final class Builder {
         private NetworkingTypes.DNSInfo dns;
         private Map<String, InterfacesTypes.InterfaceInfo> interfaces;

         public Builder(NetworkingTypes.DNSInfo dns, Map<String, InterfacesTypes.InterfaceInfo> interfaces) {
            this.dns = dns;
            this.interfaces = interfaces;
         }

         public NetworkingTypes.Info build() {
            NetworkingTypes.Info result = new NetworkingTypes.Info();
            result.setDns(this.dns);
            result.setInterfaces(this.interfaces);
            return result;
         }
      }
   }

   public static final class DNSInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private NetworkingTypes.DNSInfo.DNSMode mode;
      private String hostname;
      private List<String> servers;
      protected final StructValue __dynamicStructureFields;

      public DNSInfo() {
         this(createEmptyStructValue());
      }

      protected DNSInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public NetworkingTypes.DNSInfo.DNSMode getMode() {
         return this.mode;
      }

      public void setMode(NetworkingTypes.DNSInfo.DNSMode mode) {
         this.mode = mode;
      }

      public String getHostname() {
         return this.hostname;
      }

      public void setHostname(String hostname) {
         this.hostname = hostname;
      }

      public List<String> getServers() {
         return this.servers;
      }

      public void setServers(List<String> servers) {
         this.servers = servers;
      }

      public StructType _getType() {
         return NetworkingDefinitions.DNSInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("mode", BindingsUtil.toDataValue(this.mode, this._getType().getField("mode")));
         structValue.setField("hostname", BindingsUtil.toDataValue(this.hostname, this._getType().getField("hostname")));
         structValue.setField("servers", BindingsUtil.toDataValue(this.servers, this._getType().getField("servers")));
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
         return NetworkingDefinitions.DNSInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NetworkingTypes.DNSInfo _newInstance(StructValue structValue) {
         return new NetworkingTypes.DNSInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NetworkingDefinitions.DNSInfo.getName());
      }

      public static final class Builder {
         private NetworkingTypes.DNSInfo.DNSMode mode;
         private String hostname;
         private List<String> servers;

         public Builder(NetworkingTypes.DNSInfo.DNSMode mode, String hostname, List<String> servers) {
            this.mode = mode;
            this.hostname = hostname;
            this.servers = servers;
         }

         public NetworkingTypes.DNSInfo build() {
            NetworkingTypes.DNSInfo result = new NetworkingTypes.DNSInfo();
            result.setMode(this.mode);
            result.setHostname(this.hostname);
            result.setServers(this.servers);
            return result;
         }
      }

      public static final class DNSMode extends ApiEnumeration<NetworkingTypes.DNSInfo.DNSMode> {
         public static final NetworkingTypes.DNSInfo.DNSMode DHCP = new NetworkingTypes.DNSInfo.DNSMode("DHCP");
         public static final NetworkingTypes.DNSInfo.DNSMode STATIC = new NetworkingTypes.DNSInfo.DNSMode("STATIC");
         private static final long serialVersionUID = 1L;
         private static final NetworkingTypes.DNSInfo.DNSMode[] $VALUES;
         private static final Map<String, NetworkingTypes.DNSInfo.DNSMode> $NAME_TO_VALUE_MAP;

         private DNSMode() {
            super(NetworkingTypes.DNSInfo.DNSMode.Values._UNKNOWN.name());
         }

         private DNSMode(String name) {
            super(name);
         }

         public static NetworkingTypes.DNSInfo.DNSMode[] values() {
            return (NetworkingTypes.DNSInfo.DNSMode[])$VALUES.clone();
         }

         public static NetworkingTypes.DNSInfo.DNSMode valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               NetworkingTypes.DNSInfo.DNSMode predefined = (NetworkingTypes.DNSInfo.DNSMode)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new NetworkingTypes.DNSInfo.DNSMode(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == NetworkingTypes.DNSInfo.DNSMode.Values._UNKNOWN;
         }

         public NetworkingTypes.DNSInfo.DNSMode.Values getEnumValue() {
            try {
               return NetworkingTypes.DNSInfo.DNSMode.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return NetworkingTypes.DNSInfo.DNSMode.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new NetworkingTypes.DNSInfo.DNSMode[]{DHCP, STATIC};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            DHCP,
            STATIC,
            _UNKNOWN;
         }
      }
   }
}
