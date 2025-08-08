package com.vmware.appliance.networking.dns;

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

public interface ServersTypes {
   public static final class TestStatusInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ServersTypes.TestStatus status;
      private List<ServersTypes.Message> messages;
      protected final StructValue __dynamicStructureFields;

      public TestStatusInfo() {
         this(createEmptyStructValue());
      }

      protected TestStatusInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ServersTypes.TestStatus getStatus() {
         return this.status;
      }

      public void setStatus(ServersTypes.TestStatus status) {
         this.status = status;
      }

      public List<ServersTypes.Message> getMessages() {
         return this.messages;
      }

      public void setMessages(List<ServersTypes.Message> messages) {
         this.messages = messages;
      }

      public StructType _getType() {
         return ServersDefinitions.testStatusInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("messages", BindingsUtil.toDataValue(this.messages, this._getType().getField("messages")));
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
         return ServersDefinitions.testStatusInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ServersTypes.TestStatusInfo _newInstance(StructValue structValue) {
         return new ServersTypes.TestStatusInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ServersDefinitions.testStatusInfo.getName());
      }

      public static final class Builder {
         private ServersTypes.TestStatus status;
         private List<ServersTypes.Message> messages;

         public Builder(ServersTypes.TestStatus status, List<ServersTypes.Message> messages) {
            this.status = status;
            this.messages = messages;
         }

         public ServersTypes.TestStatusInfo build() {
            ServersTypes.TestStatusInfo result = new ServersTypes.TestStatusInfo();
            result.setStatus(this.status);
            result.setMessages(this.messages);
            return result;
         }
      }
   }

   public static final class Message implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String message;
      private ServersTypes.MessageStatus result;
      protected final StructValue __dynamicStructureFields;

      public Message() {
         this(createEmptyStructValue());
      }

      protected Message(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getMessage() {
         return this.message;
      }

      public void setMessage(String message) {
         this.message = message;
      }

      public ServersTypes.MessageStatus getResult() {
         return this.result;
      }

      public void setResult(ServersTypes.MessageStatus result) {
         this.result = result;
      }

      public StructType _getType() {
         return ServersDefinitions.message;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("message", BindingsUtil.toDataValue(this.message, this._getType().getField("message")));
         structValue.setField("result", BindingsUtil.toDataValue(this.result, this._getType().getField("result")));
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
         return ServersDefinitions.message;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ServersTypes.Message _newInstance(StructValue structValue) {
         return new ServersTypes.Message(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ServersDefinitions.message.getName());
      }

      public static final class Builder {
         private String message;
         private ServersTypes.MessageStatus result;

         public Builder(String message, ServersTypes.MessageStatus result) {
            this.message = message;
            this.result = result;
         }

         public ServersTypes.Message build() {
            ServersTypes.Message result = new ServersTypes.Message();
            result.setMessage(this.message);
            result.setResult(this.result);
            return result;
         }
      }
   }

   public static final class DNSServerConfig implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private ServersTypes.DNSServerMode mode;
      private List<String> servers;
      protected final StructValue __dynamicStructureFields;

      public DNSServerConfig() {
         this(createEmptyStructValue());
      }

      protected DNSServerConfig(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public ServersTypes.DNSServerMode getMode() {
         return this.mode;
      }

      public void setMode(ServersTypes.DNSServerMode mode) {
         this.mode = mode;
      }

      public List<String> getServers() {
         return this.servers;
      }

      public void setServers(List<String> servers) {
         this.servers = servers;
      }

      public StructType _getType() {
         return ServersDefinitions.DNSServerConfig;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("mode", BindingsUtil.toDataValue(this.mode, this._getType().getField("mode")));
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
         return ServersDefinitions.DNSServerConfig;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ServersTypes.DNSServerConfig _newInstance(StructValue structValue) {
         return new ServersTypes.DNSServerConfig(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ServersDefinitions.DNSServerConfig.getName());
      }

      public static final class Builder {
         private ServersTypes.DNSServerMode mode;
         private List<String> servers;

         public Builder(ServersTypes.DNSServerMode mode, List<String> servers) {
            this.mode = mode;
            this.servers = servers;
         }

         public ServersTypes.DNSServerConfig build() {
            ServersTypes.DNSServerConfig result = new ServersTypes.DNSServerConfig();
            result.setMode(this.mode);
            result.setServers(this.servers);
            return result;
         }
      }
   }

   public static final class MessageStatus extends ApiEnumeration<ServersTypes.MessageStatus> {
      public static final ServersTypes.MessageStatus failure = new ServersTypes.MessageStatus("failure");
      public static final ServersTypes.MessageStatus success = new ServersTypes.MessageStatus("success");
      private static final long serialVersionUID = 1L;
      private static final ServersTypes.MessageStatus[] $VALUES;
      private static final Map<String, ServersTypes.MessageStatus> $NAME_TO_VALUE_MAP;

      private MessageStatus() {
         super(ServersTypes.MessageStatus.Values._UNKNOWN.name());
      }

      private MessageStatus(String name) {
         super(name);
      }

      public static ServersTypes.MessageStatus[] values() {
         return (ServersTypes.MessageStatus[])$VALUES.clone();
      }

      public static ServersTypes.MessageStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ServersTypes.MessageStatus predefined = (ServersTypes.MessageStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ServersTypes.MessageStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ServersTypes.MessageStatus.Values._UNKNOWN;
      }

      public ServersTypes.MessageStatus.Values getEnumValue() {
         try {
            return ServersTypes.MessageStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ServersTypes.MessageStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ServersTypes.MessageStatus[]{failure, success};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         failure,
         success,
         _UNKNOWN;
      }
   }

   public static final class TestStatus extends ApiEnumeration<ServersTypes.TestStatus> {
      public static final ServersTypes.TestStatus orange = new ServersTypes.TestStatus("orange");
      public static final ServersTypes.TestStatus green = new ServersTypes.TestStatus("green");
      public static final ServersTypes.TestStatus red = new ServersTypes.TestStatus("red");
      private static final long serialVersionUID = 1L;
      private static final ServersTypes.TestStatus[] $VALUES;
      private static final Map<String, ServersTypes.TestStatus> $NAME_TO_VALUE_MAP;

      private TestStatus() {
         super(ServersTypes.TestStatus.Values._UNKNOWN.name());
      }

      private TestStatus(String name) {
         super(name);
      }

      public static ServersTypes.TestStatus[] values() {
         return (ServersTypes.TestStatus[])$VALUES.clone();
      }

      public static ServersTypes.TestStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ServersTypes.TestStatus predefined = (ServersTypes.TestStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ServersTypes.TestStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ServersTypes.TestStatus.Values._UNKNOWN;
      }

      public ServersTypes.TestStatus.Values getEnumValue() {
         try {
            return ServersTypes.TestStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ServersTypes.TestStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ServersTypes.TestStatus[]{orange, green, red};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         orange,
         green,
         red,
         _UNKNOWN;
      }
   }

   public static final class DNSServerMode extends ApiEnumeration<ServersTypes.DNSServerMode> {
      public static final ServersTypes.DNSServerMode dhcp = new ServersTypes.DNSServerMode("dhcp");
      public static final ServersTypes.DNSServerMode is_static = new ServersTypes.DNSServerMode("is_static");
      private static final long serialVersionUID = 1L;
      private static final ServersTypes.DNSServerMode[] $VALUES;
      private static final Map<String, ServersTypes.DNSServerMode> $NAME_TO_VALUE_MAP;

      private DNSServerMode() {
         super(ServersTypes.DNSServerMode.Values._UNKNOWN.name());
      }

      private DNSServerMode(String name) {
         super(name);
      }

      public static ServersTypes.DNSServerMode[] values() {
         return (ServersTypes.DNSServerMode[])$VALUES.clone();
      }

      public static ServersTypes.DNSServerMode valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            ServersTypes.DNSServerMode predefined = (ServersTypes.DNSServerMode)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new ServersTypes.DNSServerMode(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == ServersTypes.DNSServerMode.Values._UNKNOWN;
      }

      public ServersTypes.DNSServerMode.Values getEnumValue() {
         try {
            return ServersTypes.DNSServerMode.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return ServersTypes.DNSServerMode.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new ServersTypes.DNSServerMode[]{dhcp, is_static};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         dhcp,
         is_static,
         _UNKNOWN;
      }
   }
}
