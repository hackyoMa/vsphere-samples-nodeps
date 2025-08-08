package com.vmware.appliance;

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

public interface NtpTypes {
   public static final class TestRunStatus implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String server;
      private NtpTypes.ServerStatus status;
      private NtpTypes.LocalizableMessage message;
      protected final StructValue __dynamicStructureFields;

      public TestRunStatus() {
         this(createEmptyStructValue());
      }

      protected TestRunStatus(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getServer() {
         return this.server;
      }

      public void setServer(String server) {
         this.server = server;
      }

      public NtpTypes.ServerStatus getStatus() {
         return this.status;
      }

      public void setStatus(NtpTypes.ServerStatus status) {
         this.status = status;
      }

      public NtpTypes.LocalizableMessage getMessage() {
         return this.message;
      }

      public void setMessage(NtpTypes.LocalizableMessage message) {
         this.message = message;
      }

      public StructType _getType() {
         return NtpDefinitions.testRunStatus;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("server", BindingsUtil.toDataValue(this.server, this._getType().getField("server")));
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
         return NtpDefinitions.testRunStatus;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NtpTypes.TestRunStatus _newInstance(StructValue structValue) {
         return new NtpTypes.TestRunStatus(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NtpDefinitions.testRunStatus.getName());
      }

      public static final class Builder {
         private String server;
         private NtpTypes.ServerStatus status;
         private NtpTypes.LocalizableMessage message;

         public Builder(String server, NtpTypes.ServerStatus status, NtpTypes.LocalizableMessage message) {
            this.server = server;
            this.status = status;
            this.message = message;
         }

         public NtpTypes.TestRunStatus build() {
            NtpTypes.TestRunStatus result = new NtpTypes.TestRunStatus();
            result.setServer(this.server);
            result.setStatus(this.status);
            result.setMessage(this.message);
            return result;
         }
      }
   }

   public static final class LocalizableMessage implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String id;
      private String defaultMessage;
      private List<String> args;
      protected final StructValue __dynamicStructureFields;

      public LocalizableMessage() {
         this(createEmptyStructValue());
      }

      protected LocalizableMessage(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getId() {
         return this.id;
      }

      public void setId(String id) {
         this.id = id;
      }

      public String getDefaultMessage() {
         return this.defaultMessage;
      }

      public void setDefaultMessage(String defaultMessage) {
         this.defaultMessage = defaultMessage;
      }

      public List<String> getArgs() {
         return this.args;
      }

      public void setArgs(List<String> args) {
         this.args = args;
      }

      public StructType _getType() {
         return NtpDefinitions.localizableMessage;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
         structValue.setField("default_message", BindingsUtil.toDataValue(this.defaultMessage, this._getType().getField("default_message")));
         structValue.setField("args", BindingsUtil.toDataValue(this.args, this._getType().getField("args")));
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
         return NtpDefinitions.localizableMessage;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static NtpTypes.LocalizableMessage _newInstance(StructValue structValue) {
         return new NtpTypes.LocalizableMessage(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(NtpDefinitions.localizableMessage.getName());
      }

      public static final class Builder {
         private String id;
         private String defaultMessage;
         private List<String> args;

         public Builder(String id, String defaultMessage, List<String> args) {
            this.id = id;
            this.defaultMessage = defaultMessage;
            this.args = args;
         }

         public NtpTypes.LocalizableMessage build() {
            NtpTypes.LocalizableMessage result = new NtpTypes.LocalizableMessage();
            result.setId(this.id);
            result.setDefaultMessage(this.defaultMessage);
            result.setArgs(this.args);
            return result;
         }
      }
   }

   public static final class ServerStatus extends ApiEnumeration<NtpTypes.ServerStatus> {
      public static final NtpTypes.ServerStatus SERVER_REACHABLE = new NtpTypes.ServerStatus("SERVER_REACHABLE");
      public static final NtpTypes.ServerStatus SERVER_UNREACHABLE = new NtpTypes.ServerStatus("SERVER_UNREACHABLE");
      private static final long serialVersionUID = 1L;
      private static final NtpTypes.ServerStatus[] $VALUES;
      private static final Map<String, NtpTypes.ServerStatus> $NAME_TO_VALUE_MAP;

      private ServerStatus() {
         super(NtpTypes.ServerStatus.Values._UNKNOWN.name());
      }

      private ServerStatus(String name) {
         super(name);
      }

      public static NtpTypes.ServerStatus[] values() {
         return (NtpTypes.ServerStatus[])$VALUES.clone();
      }

      public static NtpTypes.ServerStatus valueOf(String name) {
         if (name == null) {
            throw new NullPointerException();
         } else {
            NtpTypes.ServerStatus predefined = (NtpTypes.ServerStatus)$NAME_TO_VALUE_MAP.get(name);
            return predefined != null ? predefined : new NtpTypes.ServerStatus(name);
         }
      }

      public boolean isUnknown() {
         return this.getEnumValue() == NtpTypes.ServerStatus.Values._UNKNOWN;
      }

      public NtpTypes.ServerStatus.Values getEnumValue() {
         try {
            return NtpTypes.ServerStatus.Values.valueOf(this.name());
         } catch (IllegalArgumentException var2) {
            return NtpTypes.ServerStatus.Values._UNKNOWN;
         }
      }

      private Object readResolve() {
         return valueOf(this.name());
      }

      static {
         $VALUES = new NtpTypes.ServerStatus[]{SERVER_REACHABLE, SERVER_UNREACHABLE};
         $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
      }

      public static enum Values {
         SERVER_REACHABLE,
         SERVER_UNREACHABLE,
         _UNKNOWN;
      }
   }
}
