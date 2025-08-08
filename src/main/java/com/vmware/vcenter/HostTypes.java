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

public interface HostTypes {
   String RESOURCE_TYPE = "HostSystem";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String host;
      private String name;
      private HostTypes.ConnectionState connectionState;
      private HostTypes.PowerState powerState;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getHost() {
         return this.host;
      }

      public void setHost(String host) {
         this.host = host;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public HostTypes.ConnectionState getConnectionState() {
         return this.connectionState;
      }

      public void setConnectionState(HostTypes.ConnectionState connectionState) {
         this.connectionState = connectionState;
      }

      public HostTypes.PowerState getPowerState() {
         return this.powerState;
      }

      public void setPowerState(HostTypes.PowerState powerState) {
         this.powerState = powerState;
      }

      public StructType _getType() {
         return HostDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("host", BindingsUtil.toDataValue(this.host, this._getType().getField("host")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("connection_state", BindingsUtil.toDataValue(this.connectionState, this._getType().getField("connection_state")));
         structValue.setField("power_state", BindingsUtil.toDataValue(this.powerState, this._getType().getField("power_state")));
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
         return HostDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static HostTypes.Summary _newInstance(StructValue structValue) {
         return new HostTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(HostDefinitions.summary.getName());
      }

      public static final class Builder {
         private String host;
         private String name;
         private HostTypes.ConnectionState connectionState;
         private HostTypes.PowerState powerState;

         public Builder(String host, String name, HostTypes.ConnectionState connectionState) {
            this.host = host;
            this.name = name;
            this.connectionState = connectionState;
         }

         public HostTypes.Summary.Builder setPowerState(HostTypes.PowerState powerState) {
            this.powerState = powerState;
            return this;
         }

         public HostTypes.Summary build() {
            HostTypes.Summary result = new HostTypes.Summary();
            result.setHost(this.host);
            result.setName(this.name);
            result.setConnectionState(this.connectionState);
            result.setPowerState(this.powerState);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> hosts;
      private Set<String> names;
      private Set<String> folders;
      private Set<String> datacenters;
      private Boolean standalone;
      private Set<String> clusters;
      private Set<HostTypes.ConnectionState> connectionStates;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getHosts() {
         return this.hosts;
      }

      public void setHosts(Set<String> hosts) {
         this.hosts = hosts;
      }

      public Set<String> getNames() {
         return this.names;
      }

      public void setNames(Set<String> names) {
         this.names = names;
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

      public Boolean getStandalone() {
         return this.standalone;
      }

      public void setStandalone(Boolean standalone) {
         this.standalone = standalone;
      }

      public Set<String> getClusters() {
         return this.clusters;
      }

      public void setClusters(Set<String> clusters) {
         this.clusters = clusters;
      }

      public Set<HostTypes.ConnectionState> getConnectionStates() {
         return this.connectionStates;
      }

      public void setConnectionStates(Set<HostTypes.ConnectionState> connectionStates) {
         this.connectionStates = connectionStates;
      }

      public StructType _getType() {
         return HostDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("hosts", BindingsUtil.toDataValue(this.hosts, this._getType().getField("hosts")));
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("folders", BindingsUtil.toDataValue(this.folders, this._getType().getField("folders")));
         structValue.setField("datacenters", BindingsUtil.toDataValue(this.datacenters, this._getType().getField("datacenters")));
         structValue.setField("standalone", BindingsUtil.toDataValue(this.standalone, this._getType().getField("standalone")));
         structValue.setField("clusters", BindingsUtil.toDataValue(this.clusters, this._getType().getField("clusters")));
         structValue.setField("connection_states", BindingsUtil.toDataValue(this.connectionStates, this._getType().getField("connection_states")));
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
         return HostDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static HostTypes.FilterSpec _newInstance(StructValue structValue) {
         return new HostTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(HostDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> hosts;
         private Set<String> names;
         private Set<String> folders;
         private Set<String> datacenters;
         private Boolean standalone;
         private Set<String> clusters;
         private Set<HostTypes.ConnectionState> connectionStates;

         public HostTypes.FilterSpec.Builder setHosts(Set<String> hosts) {
            this.hosts = hosts;
            return this;
         }

         public HostTypes.FilterSpec.Builder setNames(Set<String> names) {
            this.names = names;
            return this;
         }

         public HostTypes.FilterSpec.Builder setFolders(Set<String> folders) {
            this.folders = folders;
            return this;
         }

         public HostTypes.FilterSpec.Builder setDatacenters(Set<String> datacenters) {
            this.datacenters = datacenters;
            return this;
         }

         public HostTypes.FilterSpec.Builder setStandalone(Boolean standalone) {
            this.standalone = standalone;
            return this;
         }

         public HostTypes.FilterSpec.Builder setClusters(Set<String> clusters) {
            this.clusters = clusters;
            return this;
         }

         public HostTypes.FilterSpec.Builder setConnectionStates(Set<HostTypes.ConnectionState> connectionStates) {
            this.connectionStates = connectionStates;
            return this;
         }

         public HostTypes.FilterSpec build() {
            HostTypes.FilterSpec result = new HostTypes.FilterSpec();
            result.setHosts(this.hosts);
            result.setNames(this.names);
            result.setFolders(this.folders);
            result.setDatacenters(this.datacenters);
            result.setStandalone(this.standalone);
            result.setClusters(this.clusters);
            result.setConnectionStates(this.connectionStates);
            return result;
         }
      }
   }

   public static final class CreateSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String hostname;
      private Long port;
      private String userName;
      private char[] password;
      private String folder;
      private HostTypes.CreateSpec.ThumbprintVerification thumbprintVerification;
      private String thumbprint;
      private Boolean forceAdd;
      protected final StructValue __dynamicStructureFields;

      public CreateSpec() {
         this(createEmptyStructValue());
      }

      protected CreateSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getHostname() {
         return this.hostname;
      }

      public void setHostname(String hostname) {
         this.hostname = hostname;
      }

      public Long getPort() {
         return this.port;
      }

      public void setPort(Long port) {
         this.port = port;
      }

      public String getUserName() {
         return this.userName;
      }

      public void setUserName(String userName) {
         this.userName = userName;
      }

      public char[] getPassword() {
         return this.password;
      }

      public void setPassword(char[] password) {
         this.password = password;
      }

      public String getFolder() {
         return this.folder;
      }

      public void setFolder(String folder) {
         this.folder = folder;
      }

      public HostTypes.CreateSpec.ThumbprintVerification getThumbprintVerification() {
         return this.thumbprintVerification;
      }

      public void setThumbprintVerification(HostTypes.CreateSpec.ThumbprintVerification thumbprintVerification) {
         this.thumbprintVerification = thumbprintVerification;
      }

      public String getThumbprint() {
         return this.thumbprint;
      }

      public void setThumbprint(String thumbprint) {
         this.thumbprint = thumbprint;
      }

      public Boolean getForceAdd() {
         return this.forceAdd;
      }

      public void setForceAdd(Boolean forceAdd) {
         this.forceAdd = forceAdd;
      }

      public StructType _getType() {
         return HostDefinitions.createSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("hostname", BindingsUtil.toDataValue(this.hostname, this._getType().getField("hostname")));
         structValue.setField("port", BindingsUtil.toDataValue(this.port, this._getType().getField("port")));
         structValue.setField("user_name", BindingsUtil.toDataValue(this.userName, this._getType().getField("user_name")));
         structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
         structValue.setField("folder", BindingsUtil.toDataValue(this.folder, this._getType().getField("folder")));
         structValue.setField("thumbprint_verification", BindingsUtil.toDataValue(this.thumbprintVerification, this._getType().getField("thumbprint_verification")));
         structValue.setField("thumbprint", BindingsUtil.toDataValue(this.thumbprint, this._getType().getField("thumbprint")));
         structValue.setField("force_add", BindingsUtil.toDataValue(this.forceAdd, this._getType().getField("force_add")));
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
         return HostDefinitions.createSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static HostTypes.CreateSpec _newInstance(StructValue structValue) {
         return new HostTypes.CreateSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(HostDefinitions.createSpec.getName());
      }

      public static final class Builder {
         private String hostname;
         private Long port;
         private String userName;
         private char[] password;
         private String folder;
         private HostTypes.CreateSpec.ThumbprintVerification thumbprintVerification;
         private String thumbprint;
         private Boolean forceAdd;

         public Builder(String hostname, String userName, char[] password, HostTypes.CreateSpec.ThumbprintVerification thumbprintVerification) {
            this.hostname = hostname;
            this.userName = userName;
            this.password = password;
            this.thumbprintVerification = thumbprintVerification;
         }

         public HostTypes.CreateSpec.Builder setPort(Long port) {
            this.port = port;
            return this;
         }

         public HostTypes.CreateSpec.Builder setFolder(String folder) {
            this.folder = folder;
            return this;
         }

         public HostTypes.CreateSpec.Builder setThumbprint(String thumbprint) {
            this.thumbprint = thumbprint;
            return this;
         }

         public HostTypes.CreateSpec.Builder setForceAdd(Boolean forceAdd) {
            this.forceAdd = forceAdd;
            return this;
         }

         public HostTypes.CreateSpec build() {
            HostTypes.CreateSpec result = new HostTypes.CreateSpec();
            result.setHostname(this.hostname);
            result.setPort(this.port);
            result.setUserName(this.userName);
            result.setPassword(this.password);
            result.setFolder(this.folder);
            result.setThumbprintVerification(this.thumbprintVerification);
            result.setThumbprint(this.thumbprint);
            result.setForceAdd(this.forceAdd);
            return result;
         }
      }

      public static final class ThumbprintVerification extends ApiEnumeration<HostTypes.CreateSpec.ThumbprintVerification> {
         public static final HostTypes.CreateSpec.ThumbprintVerification NONE = new HostTypes.CreateSpec.ThumbprintVerification("NONE");
         public static final HostTypes.CreateSpec.ThumbprintVerification THUMBPRINT = new HostTypes.CreateSpec.ThumbprintVerification("THUMBPRINT");
         private static final long serialVersionUID = 1L;
         private static final HostTypes.CreateSpec.ThumbprintVerification[] $VALUES;
         private static final Map<String, HostTypes.CreateSpec.ThumbprintVerification> $NAME_TO_VALUE_MAP;

         private ThumbprintVerification() {
            super(HostTypes.CreateSpec.ThumbprintVerification.Values._UNKNOWN.name());
         }

         private ThumbprintVerification(String name) {
            super(name);
         }

         public static HostTypes.CreateSpec.ThumbprintVerification[] values() {
            return (HostTypes.CreateSpec.ThumbprintVerification[])$VALUES.clone();
         }

         public static HostTypes.CreateSpec.ThumbprintVerification valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               HostTypes.CreateSpec.ThumbprintVerification predefined = (HostTypes.CreateSpec.ThumbprintVerification)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new HostTypes.CreateSpec.ThumbprintVerification(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == HostTypes.CreateSpec.ThumbprintVerification.Values._UNKNOWN;
         }

         public HostTypes.CreateSpec.ThumbprintVerification.Values getEnumValue() {
            try {
               return HostTypes.CreateSpec.ThumbprintVerification.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return HostTypes.CreateSpec.ThumbprintVerification.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new HostTypes.CreateSpec.ThumbprintVerification[]{NONE, THUMBPRINT};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            NONE,
            THUMBPRINT,
            _UNKNOWN;
         }
      }
   }

   public static final class PowerState extends ApiEnumeration<HostTypes.PowerState> {
      public static final HostTypes.PowerState POWERED_ON = new HostTypes.PowerState("POWERED_ON");
      public static final HostTypes.PowerState POWERED_OFF = new HostTypes.PowerState("POWERED_OFF");
      public static final HostTypes.PowerState STANDBY = new HostTypes.PowerState("STANDBY");
      private static final long serialVersionUID = 1L;
      private static final HostTypes.PowerState[] $VALUES;
      private static final Map<String, HostTypes.PowerState> $NAME_TO_VALUE_MAP;

      private PowerState() {
         super(HostTypes.PowerState.Values._UNKNOWN.name());
      }

      private PowerState(String name) {
         super(name);
      }

      public static HostTypes.PowerState[] values() {
         return (HostTypes.PowerState[])$VALUES.clone();
      }

      public static HostTypes.PowerState valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            HostTypes.PowerState predefined = (HostTypes.PowerState)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new HostTypes.PowerState(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == HostTypes.PowerState.Values._UNKNOWN;
      }

      public HostTypes.PowerState.Values getEnumValue() {
         try {
            return HostTypes.PowerState.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return HostTypes.PowerState.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new HostTypes.PowerState[]{POWERED_ON, POWERED_OFF, STANDBY};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         POWERED_ON,
         POWERED_OFF,
         STANDBY,
         _UNKNOWN;
      }
   }

   public static final class ConnectionState extends ApiEnumeration<HostTypes.ConnectionState> {
      public static final HostTypes.ConnectionState CONNECTED = new HostTypes.ConnectionState("CONNECTED");
      public static final HostTypes.ConnectionState DISCONNECTED = new HostTypes.ConnectionState("DISCONNECTED");
      public static final HostTypes.ConnectionState NOT_RESPONDING = new HostTypes.ConnectionState("NOT_RESPONDING");
      private static final long serialVersionUID = 1L;
      private static final HostTypes.ConnectionState[] $VALUES;
      private static final Map<String, HostTypes.ConnectionState> $NAME_TO_VALUE_MAP;

      private ConnectionState() {
         super(HostTypes.ConnectionState.Values._UNKNOWN.name());
      }

      private ConnectionState(String name) {
         super(name);
      }

      public static HostTypes.ConnectionState[] values() {
         return (HostTypes.ConnectionState[])$VALUES.clone();
      }

      public static HostTypes.ConnectionState valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            HostTypes.ConnectionState predefined = (HostTypes.ConnectionState)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new HostTypes.ConnectionState(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == HostTypes.ConnectionState.Values._UNKNOWN;
      }

      public HostTypes.ConnectionState.Values getEnumValue() {
         try {
            return HostTypes.ConnectionState.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return HostTypes.ConnectionState.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new HostTypes.ConnectionState[]{CONNECTED, DISCONNECTED, NOT_RESPONDING};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         CONNECTED,
         DISCONNECTED,
         NOT_RESPONDING,
         _UNKNOWN;
      }
   }
}
