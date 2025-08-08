package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ServiceError implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String originalService;
   private List<String> params;
   private String defaultMessage;
   private String originalServiceErrorCode;
   private String errorCode;
   private String localizedMessage;
   protected final StructValue __dynamicStructureFields;

   public ServiceError() {
      this(createEmptyStructValue());
   }

   protected ServiceError(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getOriginalService() {
      return this.originalService;
   }

   public void setOriginalService(String originalService) {
      this.originalService = originalService;
   }

   public List<String> getParams() {
      return this.params;
   }

   public void setParams(List<String> params) {
      this.params = params;
   }

   public String getDefaultMessage() {
      return this.defaultMessage;
   }

   public void setDefaultMessage(String defaultMessage) {
      this.defaultMessage = defaultMessage;
   }

   public String getOriginalServiceErrorCode() {
      return this.originalServiceErrorCode;
   }

   public void setOriginalServiceErrorCode(String originalServiceErrorCode) {
      this.originalServiceErrorCode = originalServiceErrorCode;
   }

   public String getErrorCode() {
      return this.errorCode;
   }

   public void setErrorCode(String errorCode) {
      this.errorCode = errorCode;
   }

   public String getLocalizedMessage() {
      return this.localizedMessage;
   }

   public void setLocalizedMessage(String localizedMessage) {
      this.localizedMessage = localizedMessage;
   }

   public StructType _getType() {
      return StructDefinitions.serviceError;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("original_service", BindingsUtil.toDataValue(this.originalService, this._getType().getField("original_service")));
      structValue.setField("params", BindingsUtil.toDataValue(this.params, this._getType().getField("params")));
      structValue.setField("default_message", BindingsUtil.toDataValue(this.defaultMessage, this._getType().getField("default_message")));
      structValue.setField("original_service_error_code", BindingsUtil.toDataValue(this.originalServiceErrorCode, this._getType().getField("original_service_error_code")));
      structValue.setField("error_code", BindingsUtil.toDataValue(this.errorCode, this._getType().getField("error_code")));
      structValue.setField("localized_message", BindingsUtil.toDataValue(this.localizedMessage, this._getType().getField("localized_message")));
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
      return StructDefinitions.serviceError;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ServiceError _newInstance(StructValue structValue) {
      return new ServiceError(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.serviceError.getName());
   }

   public static final class Builder {
      private String originalService;
      private List<String> params;
      private String defaultMessage;
      private String originalServiceErrorCode;
      private String errorCode;
      private String localizedMessage;

      public Builder(String originalService, String originalServiceErrorCode, String errorCode) {
         this.originalService = originalService;
         this.originalServiceErrorCode = originalServiceErrorCode;
         this.errorCode = errorCode;
      }

      public ServiceError.Builder setParams(List<String> params) {
         this.params = params;
         return this;
      }

      public ServiceError.Builder setDefaultMessage(String defaultMessage) {
         this.defaultMessage = defaultMessage;
         return this;
      }

      public ServiceError.Builder setLocalizedMessage(String localizedMessage) {
         this.localizedMessage = localizedMessage;
         return this;
      }

      public ServiceError build() {
         ServiceError result = new ServiceError();
         result.setOriginalService(this.originalService);
         result.setParams(this.params);
         result.setDefaultMessage(this.defaultMessage);
         result.setOriginalServiceErrorCode(this.originalServiceErrorCode);
         result.setErrorCode(this.errorCode);
         result.setLocalizedMessage(this.localizedMessage);
         return result;
      }
   }
}
