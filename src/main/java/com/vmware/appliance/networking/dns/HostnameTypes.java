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

public interface HostnameTypes {
   public static final class TestStatusInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private HostnameTypes.TestStatus status;
      private List<HostnameTypes.Message> messages;
      protected final StructValue __dynamicStructureFields;

      public TestStatusInfo() {
         this(createEmptyStructValue());
      }

      protected TestStatusInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public HostnameTypes.TestStatus getStatus() {
         return this.status;
      }

      public void setStatus(HostnameTypes.TestStatus status) {
         this.status = status;
      }

      public List<HostnameTypes.Message> getMessages() {
         return this.messages;
      }

      public void setMessages(List<HostnameTypes.Message> messages) {
         this.messages = messages;
      }

      public StructType _getType() {
         return HostnameDefinitions.testStatusInfo;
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
         return HostnameDefinitions.testStatusInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static HostnameTypes.TestStatusInfo _newInstance(StructValue structValue) {
         return new HostnameTypes.TestStatusInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(HostnameDefinitions.testStatusInfo.getName());
      }

      public static final class Builder {
         private HostnameTypes.TestStatus status;
         private List<HostnameTypes.Message> messages;

         public Builder(HostnameTypes.TestStatus status, List<HostnameTypes.Message> messages) {
            this.status = status;
            this.messages = messages;
         }

         public HostnameTypes.TestStatusInfo build() {
            HostnameTypes.TestStatusInfo result = new HostnameTypes.TestStatusInfo();
            result.setStatus(this.status);
            result.setMessages(this.messages);
            return result;
         }
      }
   }

   public static final class Message implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String message;
      private HostnameTypes.MessageStatus result;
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

      public HostnameTypes.MessageStatus getResult() {
         return this.result;
      }

      public void setResult(HostnameTypes.MessageStatus result) {
         this.result = result;
      }

      public StructType _getType() {
         return HostnameDefinitions.message;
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
         return HostnameDefinitions.message;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static HostnameTypes.Message _newInstance(StructValue structValue) {
         return new HostnameTypes.Message(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(HostnameDefinitions.message.getName());
      }

      public static final class Builder {
         private String message;
         private HostnameTypes.MessageStatus result;

         public Builder(String message, HostnameTypes.MessageStatus result) {
            this.message = message;
            this.result = result;
         }

         public HostnameTypes.Message build() {
            HostnameTypes.Message result = new HostnameTypes.Message();
            result.setMessage(this.message);
            result.setResult(this.result);
            return result;
         }
      }
   }

   public static final class MessageStatus extends ApiEnumeration<HostnameTypes.MessageStatus> {
      public static final HostnameTypes.MessageStatus failure = new HostnameTypes.MessageStatus("failure");
      public static final HostnameTypes.MessageStatus success = new HostnameTypes.MessageStatus("success");
      private static final long serialVersionUID = 1L;
      private static final HostnameTypes.MessageStatus[] $VALUES;
      private static final Map<String, HostnameTypes.MessageStatus> $NAME_TO_VALUE_MAP;

      private MessageStatus() {
         super(HostnameTypes.MessageStatus.Values._UNKNOWN.name());
      }

      private MessageStatus(String name) {
         super(name);
      }

      public static HostnameTypes.MessageStatus[] values() {
         return (HostnameTypes.MessageStatus[])$VALUES.clone();
      }

      public static HostnameTypes.MessageStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            HostnameTypes.MessageStatus predefined = (HostnameTypes.MessageStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new HostnameTypes.MessageStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == HostnameTypes.MessageStatus.Values._UNKNOWN;
      }

      public HostnameTypes.MessageStatus.Values getEnumValue() {
         try {
            return HostnameTypes.MessageStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return HostnameTypes.MessageStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new HostnameTypes.MessageStatus[]{failure, success};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         failure,
         success,
         _UNKNOWN;
      }
   }

   public static final class TestStatus extends ApiEnumeration<HostnameTypes.TestStatus> {
      public static final HostnameTypes.TestStatus orange = new HostnameTypes.TestStatus("orange");
      public static final HostnameTypes.TestStatus green = new HostnameTypes.TestStatus("green");
      public static final HostnameTypes.TestStatus red = new HostnameTypes.TestStatus("red");
      private static final long serialVersionUID = 1L;
      private static final HostnameTypes.TestStatus[] $VALUES;
      private static final Map<String, HostnameTypes.TestStatus> $NAME_TO_VALUE_MAP;

      private TestStatus() {
         super(HostnameTypes.TestStatus.Values._UNKNOWN.name());
      }

      private TestStatus(String name) {
         super(name);
      }

      public static HostnameTypes.TestStatus[] values() {
         return (HostnameTypes.TestStatus[])$VALUES.clone();
      }

      public static HostnameTypes.TestStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            HostnameTypes.TestStatus predefined = (HostnameTypes.TestStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new HostnameTypes.TestStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == HostnameTypes.TestStatus.Values._UNKNOWN;
      }

      public HostnameTypes.TestStatus.Values getEnumValue() {
         try {
            return HostnameTypes.TestStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return HostnameTypes.TestStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new HostnameTypes.TestStatus[]{orange, green, red};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         orange,
         green,
         red,
         _UNKNOWN;
      }
   }
}
