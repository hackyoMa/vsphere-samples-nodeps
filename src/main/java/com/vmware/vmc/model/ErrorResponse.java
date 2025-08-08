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

public final class ErrorResponse implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private long status;
   private String path;
   private boolean retryable;
   private String errorCode;
   private List<String> errorMessages;
   protected final StructValue __dynamicStructureFields;

   public ErrorResponse() {
      this(createEmptyStructValue());
   }

   protected ErrorResponse(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public long getStatus() {
      return this.status;
   }

   public void setStatus(long status) {
      this.status = status;
   }

   public String getPath() {
      return this.path;
   }

   public void setPath(String path) {
      this.path = path;
   }

   public boolean getRetryable() {
      return this.retryable;
   }

   public void setRetryable(boolean retryable) {
      this.retryable = retryable;
   }

   public String getErrorCode() {
      return this.errorCode;
   }

   public void setErrorCode(String errorCode) {
      this.errorCode = errorCode;
   }

   public List<String> getErrorMessages() {
      return this.errorMessages;
   }

   public void setErrorMessages(List<String> errorMessages) {
      this.errorMessages = errorMessages;
   }

   public StructType _getType() {
      return StructDefinitions.errorResponse;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
      structValue.setField("path", BindingsUtil.toDataValue(this.path, this._getType().getField("path")));
      structValue.setField("retryable", BindingsUtil.toDataValue(this.retryable, this._getType().getField("retryable")));
      structValue.setField("error_code", BindingsUtil.toDataValue(this.errorCode, this._getType().getField("error_code")));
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
      return StructDefinitions.errorResponse;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ErrorResponse _newInstance(StructValue structValue) {
      return new ErrorResponse(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.errorResponse.getName());
   }

   public static final class Builder {
      private long status;
      private String path;
      private boolean retryable;
      private String errorCode;
      private List<String> errorMessages;

      public Builder(long status, String path, boolean retryable, String errorCode, List<String> errorMessages) {
         this.status = status;
         this.path = path;
         this.retryable = retryable;
         this.errorCode = errorCode;
         this.errorMessages = errorMessages;
      }

      public ErrorResponse build() {
         ErrorResponse result = new ErrorResponse();
         result.setStatus(this.status);
         result.setPath(this.path);
         result.setRetryable(this.retryable);
         result.setErrorCode(this.errorCode);
         result.setErrorMessages(this.errorMessages);
         return result;
      }
   }
}
