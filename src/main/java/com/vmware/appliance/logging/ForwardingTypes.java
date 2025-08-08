package com.vmware.appliance.logging;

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
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ForwardingTypes {
   public static final class ConnectionStatus implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String hostname;
      private ForwardingTypes.ConnectionStatus.State state;
      private LocalizableMessage message;
      protected final StructValue __dynamicStructureFields;

      public ConnectionStatus() {
         this(createEmptyStructValue());
      }

      protected ConnectionStatus(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getHostname() {
         return this.hostname;
      }

      public void setHostname(String hostname) {
         this.hostname = hostname;
      }

      public ForwardingTypes.ConnectionStatus.State getState() {
         return this.state;
      }

      public void setState(ForwardingTypes.ConnectionStatus.State state) {
         this.state = state;
      }

      public LocalizableMessage getMessage() {
         return this.message;
      }

      public void setMessage(LocalizableMessage message) {
         this.message = message;
      }

      public StructType _getType() {
         return ForwardingDefinitions.connectionStatus;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("hostname", BindingsUtil.toDataValue(this.hostname, this._getType().getField("hostname")));
         structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
         structValue.setField("message", BindingsUtil.toDataValue(this.message, this._getType().getField("message")));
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
         return ForwardingDefinitions.connectionStatus;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ForwardingTypes.ConnectionStatus _newInstance(StructValue structValue) {
         return new ForwardingTypes.ConnectionStatus(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ForwardingDefinitions.connectionStatus.getName());
      }

      public static final class Builder {
         private String hostname;
         private ForwardingTypes.ConnectionStatus.State state;
         private LocalizableMessage message;

         public Builder(String hostname, ForwardingTypes.ConnectionStatus.State state) {
            this.hostname = hostname;
            this.state = state;
         }

         public ForwardingTypes.ConnectionStatus.Builder setMessage(LocalizableMessage message) {
            this.message = message;
            return this;
         }

         public ForwardingTypes.ConnectionStatus build() {
            ForwardingTypes.ConnectionStatus result = new ForwardingTypes.ConnectionStatus();
            result.setHostname(this.hostname);
            result.setState(this.state);
            result.setMessage(this.message);
            return result;
         }
      }

      public static final class State extends ApiEnumeration<ForwardingTypes.ConnectionStatus.State> {
         public static final ForwardingTypes.ConnectionStatus.State UP = new ForwardingTypes.ConnectionStatus.State("UP");
         public static final ForwardingTypes.ConnectionStatus.State DOWN = new ForwardingTypes.ConnectionStatus.State("DOWN");
         public static final ForwardingTypes.ConnectionStatus.State UNKNOWN = new ForwardingTypes.ConnectionStatus.State("UNKNOWN");
         private static final long serialVersionUID = 1L;
         private static final ForwardingTypes.ConnectionStatus.State[] $VALUES;
         private static final Map<String, ForwardingTypes.ConnectionStatus.State> $NAME_TO_VALUE_MAP;

         private State() {
            super(ForwardingTypes.ConnectionStatus.State.Values._UNKNOWN.name());
         }

         private State(String name) {
            super(name);
         }

         public static ForwardingTypes.ConnectionStatus.State[] values() {
            return (ForwardingTypes.ConnectionStatus.State[])$VALUES.clone();
         }

         public static ForwardingTypes.ConnectionStatus.State valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               ForwardingTypes.ConnectionStatus.State predefined = (ForwardingTypes.ConnectionStatus.State)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new ForwardingTypes.ConnectionStatus.State(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == ForwardingTypes.ConnectionStatus.State.Values._UNKNOWN;
         }

         public ForwardingTypes.ConnectionStatus.State.Values getEnumValue() {
            try {
               return ForwardingTypes.ConnectionStatus.State.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return ForwardingTypes.ConnectionStatus.State.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new ForwardingTypes.ConnectionStatus.State[]{UP, DOWN, UNKNOWN};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            UP,
            DOWN,
            UNKNOWN,
            _UNKNOWN;
         }
      }
   }

   public static final class Config implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String hostname;
      private long port;
      private ForwardingTypes.Protocol protocol;
      protected final StructValue __dynamicStructureFields;

      public Config() {
         this(createEmptyStructValue());
      }

      protected Config(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getHostname() {
         return this.hostname;
      }

      public void setHostname(String hostname) {
         this.hostname = hostname;
      }

      public long getPort() {
         return this.port;
      }

      public void setPort(long port) {
         this.port = port;
      }

      public ForwardingTypes.Protocol getProtocol() {
         return this.protocol;
      }

      public void setProtocol(ForwardingTypes.Protocol protocol) {
         this.protocol = protocol;
      }

      public StructType _getType() {
         return ForwardingDefinitions.config;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("hostname", BindingsUtil.toDataValue(this.hostname, this._getType().getField("hostname")));
         structValue.setField("port", BindingsUtil.toDataValue(this.port, this._getType().getField("port")));
         structValue.setField("protocol", BindingsUtil.toDataValue(this.protocol, this._getType().getField("protocol")));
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
         return ForwardingDefinitions.config;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ForwardingTypes.Config _newInstance(StructValue structValue) {
         return new ForwardingTypes.Config(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ForwardingDefinitions.config.getName());
      }

      public static final class Builder {
         private String hostname;
         private long port;
         private ForwardingTypes.Protocol protocol;

         public Builder(String hostname, long port, ForwardingTypes.Protocol protocol) {
            this.hostname = hostname;
            this.port = port;
            this.protocol = protocol;
         }

         public ForwardingTypes.Config build() {
            ForwardingTypes.Config result = new ForwardingTypes.Config();
            result.setHostname(this.hostname);
            result.setPort(this.port);
            result.setProtocol(this.protocol);
            return result;
         }
      }
   }

   public static final class Protocol extends ApiEnumeration<ForwardingTypes.Protocol> {
      public static final ForwardingTypes.Protocol TLS = new ForwardingTypes.Protocol("TLS");
      public static final ForwardingTypes.Protocol UDP = new ForwardingTypes.Protocol("UDP");
      public static final ForwardingTypes.Protocol TCP = new ForwardingTypes.Protocol("TCP");
      private static final long serialVersionUID = 1L;
      private static final ForwardingTypes.Protocol[] $VALUES;
      private static final Map<String, ForwardingTypes.Protocol> $NAME_TO_VALUE_MAP;

      private Protocol() {
         super(ForwardingTypes.Protocol.Values._UNKNOWN.name());
      }

      private Protocol(String name) {
         super(name);
      }

      public static ForwardingTypes.Protocol[] values() {
         return (ForwardingTypes.Protocol[])$VALUES.clone();
      }

      public static ForwardingTypes.Protocol valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ForwardingTypes.Protocol predefined = (ForwardingTypes.Protocol)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ForwardingTypes.Protocol(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ForwardingTypes.Protocol.Values._UNKNOWN;
      }

      public ForwardingTypes.Protocol.Values getEnumValue() {
         try {
            return ForwardingTypes.Protocol.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ForwardingTypes.Protocol.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ForwardingTypes.Protocol[]{TLS, UDP, TCP};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         TLS,
         UDP,
         TCP,
         _UNKNOWN;
      }
   }
}
