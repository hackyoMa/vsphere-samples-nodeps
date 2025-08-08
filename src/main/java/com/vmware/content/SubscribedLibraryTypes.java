package com.vmware.content;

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
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface SubscribedLibraryTypes {
   public static final class ProbeResult implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private SubscribedLibraryTypes.ProbeResult.Status status;
      private String sslThumbprint;
      private List<LocalizableMessage> errorMessages;
      protected final StructValue __dynamicStructureFields;

      public ProbeResult() {
         this(createEmptyStructValue());
      }

      protected ProbeResult(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public SubscribedLibraryTypes.ProbeResult.Status getStatus() {
         return this.status;
      }

      public void setStatus(SubscribedLibraryTypes.ProbeResult.Status status) {
         this.status = status;
      }

      public String getSslThumbprint() {
         return this.sslThumbprint;
      }

      public void setSslThumbprint(String sslThumbprint) {
         this.sslThumbprint = sslThumbprint;
      }

      public List<LocalizableMessage> getErrorMessages() {
         return this.errorMessages;
      }

      public void setErrorMessages(List<LocalizableMessage> errorMessages) {
         this.errorMessages = errorMessages;
      }

      public StructType _getType() {
         return SubscribedLibraryDefinitions.probeResult;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
         structValue.setField("ssl_thumbprint", BindingsUtil.toDataValue(this.sslThumbprint, this._getType().getField("ssl_thumbprint")));
         structValue.setField("error_messages", BindingsUtil.toDataValue(this.errorMessages, this._getType().getField("error_messages")));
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
         return SubscribedLibraryDefinitions.probeResult;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static SubscribedLibraryTypes.ProbeResult _newInstance(StructValue structValue) {
         return new SubscribedLibraryTypes.ProbeResult(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(SubscribedLibraryDefinitions.probeResult.getName());
      }

      public static final class Builder {
         private SubscribedLibraryTypes.ProbeResult.Status status;
         private String sslThumbprint;
         private List<LocalizableMessage> errorMessages;

         public Builder(SubscribedLibraryTypes.ProbeResult.Status status, List<LocalizableMessage> errorMessages) {
            this.status = status;
            this.errorMessages = errorMessages;
         }

         public SubscribedLibraryTypes.ProbeResult.Builder setSslThumbprint(String sslThumbprint) {
            this.sslThumbprint = sslThumbprint;
            return this;
         }

         public SubscribedLibraryTypes.ProbeResult build() {
            SubscribedLibraryTypes.ProbeResult result = new SubscribedLibraryTypes.ProbeResult();
            result.setStatus(this.status);
            result.setSslThumbprint(this.sslThumbprint);
            result.setErrorMessages(this.errorMessages);
            return result;
         }
      }

      public static final class Status extends ApiEnumeration<SubscribedLibraryTypes.ProbeResult.Status> {
         public static final SubscribedLibraryTypes.ProbeResult.Status SUCCESS = new SubscribedLibraryTypes.ProbeResult.Status("SUCCESS");
         public static final SubscribedLibraryTypes.ProbeResult.Status INVALID_URL = new SubscribedLibraryTypes.ProbeResult.Status("INVALID_URL");
         public static final SubscribedLibraryTypes.ProbeResult.Status TIMED_OUT = new SubscribedLibraryTypes.ProbeResult.Status("TIMED_OUT");
         public static final SubscribedLibraryTypes.ProbeResult.Status HOST_NOT_FOUND = new SubscribedLibraryTypes.ProbeResult.Status("HOST_NOT_FOUND");
         public static final SubscribedLibraryTypes.ProbeResult.Status RESOURCE_NOT_FOUND = new SubscribedLibraryTypes.ProbeResult.Status("RESOURCE_NOT_FOUND");
         public static final SubscribedLibraryTypes.ProbeResult.Status INVALID_CREDENTIALS = new SubscribedLibraryTypes.ProbeResult.Status("INVALID_CREDENTIALS");
         public static final SubscribedLibraryTypes.ProbeResult.Status CERTIFICATE_ERROR = new SubscribedLibraryTypes.ProbeResult.Status("CERTIFICATE_ERROR");
         public static final SubscribedLibraryTypes.ProbeResult.Status UNKNOWN_ERROR = new SubscribedLibraryTypes.ProbeResult.Status("UNKNOWN_ERROR");
         private static final long serialVersionUID = 1L;
         private static final SubscribedLibraryTypes.ProbeResult.Status[] $VALUES;
         private static final Map<String, SubscribedLibraryTypes.ProbeResult.Status> $NAME_TO_VALUE_MAP;

         private Status() {
            super(SubscribedLibraryTypes.ProbeResult.Status.Values._UNKNOWN.name());
         }

         private Status(String name) {
            super(name);
         }

         public static SubscribedLibraryTypes.ProbeResult.Status[] values() {
            return (SubscribedLibraryTypes.ProbeResult.Status[])$VALUES.clone();
         }

         public static SubscribedLibraryTypes.ProbeResult.Status valueOf(String name) {
            if (name == null) {
               throw new NullPointerException();
            } else {
               SubscribedLibraryTypes.ProbeResult.Status predefined = (SubscribedLibraryTypes.ProbeResult.Status)$NAME_TO_VALUE_MAP.get(name);
               return predefined != null ? predefined : new SubscribedLibraryTypes.ProbeResult.Status(name);
            }
         }

         public boolean isUnknown() {
            return this.getEnumValue() == SubscribedLibraryTypes.ProbeResult.Status.Values._UNKNOWN;
         }

         public SubscribedLibraryTypes.ProbeResult.Status.Values getEnumValue() {
            try {
               return SubscribedLibraryTypes.ProbeResult.Status.Values.valueOf(this.name());
            } catch (IllegalArgumentException var2) {
               return SubscribedLibraryTypes.ProbeResult.Status.Values._UNKNOWN;
            }
         }

         private Object readResolve() {
            return valueOf(this.name());
         }

         static {
            $VALUES = new SubscribedLibraryTypes.ProbeResult.Status[]{SUCCESS, INVALID_URL, TIMED_OUT, HOST_NOT_FOUND, RESOURCE_NOT_FOUND, INVALID_CREDENTIALS, CERTIFICATE_ERROR, UNKNOWN_ERROR};
            $NAME_TO_VALUE_MAP = ApiEnumeration.buildNameMap($VALUES);
         }

         public static enum Values {
            SUCCESS,
            INVALID_URL,
            TIMED_OUT,
            HOST_NOT_FOUND,
            RESOURCE_NOT_FOUND,
            INVALID_CREDENTIALS,
            CERTIFICATE_ERROR,
            UNKNOWN_ERROR,
            _UNKNOWN;
         }
      }
   }
}
