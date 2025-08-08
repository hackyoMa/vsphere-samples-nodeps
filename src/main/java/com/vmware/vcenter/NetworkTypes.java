package com.vmware.vcenter;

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

public interface NetworkTypes {
   String RESOURCE_TYPE = "Network";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String network;
      private String name;
      private NetworkTypes.Type type;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getNetwork() {
         return this.network;
      }

      public void setNetwork(String network) {
         this.network = network;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public NetworkTypes.Type getType() {
         return this.type;
      }

      public void setType(NetworkTypes.Type type) {
         this.type = type;
      }

      public StructType _getType() {
         return NetworkDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("network", BindingsUtil.toDataValue(this.network, this._getType().getField("network")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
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
         return NetworkDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NetworkTypes.Summary _newInstance(StructValue structValue) {
         return new NetworkTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NetworkDefinitions.summary.getName());
      }

      public static final class Builder {
         private String network;
         private String name;
         private NetworkTypes.Type type;

         public Builder(String network, String name, NetworkTypes.Type type) {
            this.network = network;
            this.name = name;
            this.type = type;
         }

         public NetworkTypes.Summary build() {
            NetworkTypes.Summary result = new NetworkTypes.Summary();
            result.setNetwork(this.network);
            result.setName(this.name);
            result.setType(this.type);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> networks;
      private Set<String> names;
      private Set<NetworkTypes.Type> types;
      private Set<String> folders;
      private Set<String> datacenters;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getNetworks() {
         return this.networks;
      }

      public void setNetworks(Set<String> networks) {
         this.networks = networks;
      }

      public Set<String> getNames() {
         return this.names;
      }

      public void setNames(Set<String> names) {
         this.names = names;
      }

      public Set<NetworkTypes.Type> getTypes() {
         return this.types;
      }

      public void setTypes(Set<NetworkTypes.Type> types) {
         this.types = types;
      }

      public Set<String> getFolders() {
         return this.folders;
      }

      public void setFolders(Set<String> folders) {
         this.folders = folders;
      }

      public Set<String> getDatacenters() {
         return this.datacenters;
      }

      public void setDatacenters(Set<String> datacenters) {
         this.datacenters = datacenters;
      }

      public StructType _getType() {
         return NetworkDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("networks", BindingsUtil.toDataValue(this.networks, this._getType().getField("networks")));
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("types", BindingsUtil.toDataValue(this.types, this._getType().getField("types")));
         structValue.setField("folders", BindingsUtil.toDataValue(this.folders, this._getType().getField("folders")));
         structValue.setField("datacenters", BindingsUtil.toDataValue(this.datacenters, this._getType().getField("datacenters")));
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
         return NetworkDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NetworkTypes.FilterSpec _newInstance(StructValue structValue) {
         return new NetworkTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NetworkDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> networks;
         private Set<String> names;
         private Set<NetworkTypes.Type> types;
         private Set<String> folders;
         private Set<String> datacenters;

         public NetworkTypes.FilterSpec.Builder setNetworks(Set<String> networks) {
            this.networks = networks;
            return this;
         }

         public NetworkTypes.FilterSpec.Builder setNames(Set<String> names) {
            this.names = names;
            return this;
         }

         public NetworkTypes.FilterSpec.Builder setTypes(Set<NetworkTypes.Type> types) {
            this.types = types;
            return this;
         }

         public NetworkTypes.FilterSpec.Builder setFolders(Set<String> folders) {
            this.folders = folders;
            return this;
         }

         public NetworkTypes.FilterSpec.Builder setDatacenters(Set<String> datacenters) {
            this.datacenters = datacenters;
            return this;
         }

         public NetworkTypes.FilterSpec build() {
            NetworkTypes.FilterSpec result = new NetworkTypes.FilterSpec();
            result.setNetworks(this.networks);
            result.setNames(this.names);
            result.setTypes(this.types);
            result.setFolders(this.folders);
            result.setDatacenters(this.datacenters);
            return result;
         }
      }
   }

   public static final class Type extends ApiEnumeration<NetworkTypes.Type> {
      public static final NetworkTypes.Type STANDARD_PORTGROUP = new NetworkTypes.Type("STANDARD_PORTGROUP");
      public static final NetworkTypes.Type DISTRIBUTED_PORTGROUP = new NetworkTypes.Type("DISTRIBUTED_PORTGROUP");
      public static final NetworkTypes.Type OPAQUE_NETWORK = new NetworkTypes.Type("OPAQUE_NETWORK");
      private static final long serialVersionUID = 1L;
      private static final NetworkTypes.Type[] $VALUES;
      private static final Map<String, NetworkTypes.Type> $NAME_TO_VALUE_MAP;

      private Type() {
         super(NetworkTypes.Type.Values._UNKNOWN.name());
      }

      private Type(String name) {
         super(name);
      }

      public static NetworkTypes.Type[] values() {
         return (NetworkTypes.Type[])$VALUES.clone();
      }

      public static NetworkTypes.Type valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            NetworkTypes.Type predefined = (NetworkTypes.Type)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new NetworkTypes.Type(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == NetworkTypes.Type.Values._UNKNOWN;
      }

      public NetworkTypes.Type.Values getEnumValue() {
         try {
            return NetworkTypes.Type.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return NetworkTypes.Type.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new NetworkTypes.Type[]{STANDARD_PORTGROUP, DISTRIBUTED_PORTGROUP, OPAQUE_NETWORK};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         STANDARD_PORTGROUP,
         DISTRIBUTED_PORTGROUP,
         OPAQUE_NETWORK,
         _UNKNOWN;
      }
   }
}
