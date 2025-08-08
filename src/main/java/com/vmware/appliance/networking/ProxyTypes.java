package com.vmware.appliance.networking;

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

public interface ProxyTypes {
   public static final class TestResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ProxyTypes.ServerStatus status;
      private LocalizableMessage message;
      protected final StructValue __dynamicStructureFields;

      public TestResult() {
         this(createEmptyStructValue());
      }

      protected TestResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ProxyTypes.ServerStatus getStatus() {
         return this.status;
      }

      public void setStatus(ProxyTypes.ServerStatus status) {
         this.status = status;
      }

      public LocalizableMessage getMessage() {
         return this.message;
      }

      public void setMessage(LocalizableMessage message) {
         this.message = message;
      }

      public StructType _getType() {
         return ProxyDefinitions.testResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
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
         return ProxyDefinitions.testResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ProxyTypes.TestResult _newInstance(StructValue structValue) {
         return new ProxyTypes.TestResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ProxyDefinitions.testResult.getName());
      }

      public static final class Builder {
         private ProxyTypes.ServerStatus status;
         private LocalizableMessage message;

         public Builder(ProxyTypes.ServerStatus status, LocalizableMessage message) {
            this.status = status;
            this.message = message;
         }

         public ProxyTypes.TestResult build() {
            ProxyTypes.TestResult result = new ProxyTypes.TestResult();
            result.setStatus(this.status);
            result.setMessage(this.message);
            return result;
         }
      }
   }

   public static final class Config implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String server;
      private long port;
      private String username;
      private char[] password;
      private boolean enabled;
      protected final StructValue __dynamicStructureFields;

      public Config() {
         this(createEmptyStructValue());
      }

      protected Config(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getServer() {
         return this.server;
      }

      public void setServer(String server) {
         this.server = server;
      }

      public long getPort() {
         return this.port;
      }

      public void setPort(long port) {
         this.port = port;
      }

      public String getUsername() {
         return this.username;
      }

      public void setUsername(String username) {
         this.username = username;
      }

      public char[] getPassword() {
         return this.password;
      }

      public void setPassword(char[] password) {
         this.password = password;
      }

      public boolean getEnabled() {
         return this.enabled;
      }

      public void setEnabled(boolean enabled) {
         this.enabled = enabled;
      }

      public StructType _getType() {
         return ProxyDefinitions.config;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("server", BindingsUtil.toDataValue(this.server, this._getType().getField("server")));
         structValue.setField("port", BindingsUtil.toDataValue(this.port, this._getType().getField("port")));
         structValue.setField("username", BindingsUtil.toDataValue(this.username, this._getType().getField("username")));
         structValue.setField("password", BindingsUtil.toDataValue(this.password, this._getType().getField("password")));
         structValue.setField("enabled", BindingsUtil.toDataValue(this.enabled, this._getType().getField("enabled")));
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
         return ProxyDefinitions.config;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ProxyTypes.Config _newInstance(StructValue structValue) {
         return new ProxyTypes.Config(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ProxyDefinitions.config.getName());
      }

      public static final class Builder {
         private String server;
         private long port;
         private String username;
         private char[] password;
         private boolean enabled;

         public Builder(String server, long port, boolean enabled) {
            this.server = server;
            this.port = port;
            this.enabled = enabled;
         }

         public ProxyTypes.Config.Builder setUsername(String username) {
            this.username = username;
            return this;
         }

         public ProxyTypes.Config.Builder setPassword(char[] password) {
            this.password = password;
            return this;
         }

         public ProxyTypes.Config build() {
            ProxyTypes.Config result = new ProxyTypes.Config();
            result.setServer(this.server);
            result.setPort(this.port);
            result.setUsername(this.username);
            result.setPassword(this.password);
            result.setEnabled(this.enabled);
            return result;
         }
      }
   }

   public static final class ServerStatus extends ApiEnumeration<ProxyTypes.ServerStatus> {
      public static final ProxyTypes.ServerStatus SERVER_REACHABLE = new ProxyTypes.ServerStatus("SERVER_REACHABLE");
      public static final ProxyTypes.ServerStatus SERVER_UNREACHABLE = new ProxyTypes.ServerStatus("SERVER_UNREACHABLE");
      private static final long serialVersionUID = 1L;
      private static final ProxyTypes.ServerStatus[] $VALUES;
      private static final Map<String, ProxyTypes.ServerStatus> $NAME_TO_VALUE_MAP;

      private ServerStatus() {
         super(ProxyTypes.ServerStatus.Values._UNKNOWN.name());
      }

      private ServerStatus(String name) {
         super(name);
      }

      public static ProxyTypes.ServerStatus[] values() {
         return (ProxyTypes.ServerStatus[])$VALUES.clone();
      }

      public static ProxyTypes.ServerStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ProxyTypes.ServerStatus predefined = (ProxyTypes.ServerStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ProxyTypes.ServerStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ProxyTypes.ServerStatus.Values._UNKNOWN;
      }

      public ProxyTypes.ServerStatus.Values getEnumValue() {
         try {
            return ProxyTypes.ServerStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ProxyTypes.ServerStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ProxyTypes.ServerStatus[]{SERVER_REACHABLE, SERVER_UNREACHABLE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SERVER_REACHABLE,
         SERVER_UNREACHABLE,
         _UNKNOWN;
      }
   }

   public static final class Protocol extends ApiEnumeration<ProxyTypes.Protocol> {
      public static final ProxyTypes.Protocol HTTP = new ProxyTypes.Protocol("HTTP");
      public static final ProxyTypes.Protocol HTTPS = new ProxyTypes.Protocol("HTTPS");
      public static final ProxyTypes.Protocol FTP = new ProxyTypes.Protocol("FTP");
      private static final long serialVersionUID = 1L;
      private static final ProxyTypes.Protocol[] $VALUES;
      private static final Map<String, ProxyTypes.Protocol> $NAME_TO_VALUE_MAP;

      private Protocol() {
         super(ProxyTypes.Protocol.Values._UNKNOWN.name());
      }

      private Protocol(String name) {
         super(name);
      }

      public static ProxyTypes.Protocol[] values() {
         return (ProxyTypes.Protocol[])$VALUES.clone();
      }

      public static ProxyTypes.Protocol valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ProxyTypes.Protocol predefined = (ProxyTypes.Protocol)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ProxyTypes.Protocol(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ProxyTypes.Protocol.Values._UNKNOWN;
      }

      public ProxyTypes.Protocol.Values getEnumValue() {
         try {
            return ProxyTypes.Protocol.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ProxyTypes.Protocol.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ProxyTypes.Protocol[]{HTTP, HTTPS, FTP};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         HTTP,
         HTTPS,
         FTP,
         _UNKNOWN;
      }
   }
}
