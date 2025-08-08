package com.vmware.vmc.model;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class EdgeJob implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String status;
   private String edgeId;
   private String module;
   private String jobId;
   private String errorCode;
   private List<Result> result;
   private Calendar startTime;
   private String message;
   private Calendar endTime;
   protected final StructValue __dynamicStructureFields;

   public EdgeJob() {
      this(createEmptyStructValue());
   }

   protected EdgeJob(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String status) {
      this.status = status;
   }

   public String getEdgeId() {
      return this.edgeId;
   }

   public void setEdgeId(String edgeId) {
      this.edgeId = edgeId;
   }

   public String getModule() {
      return this.module;
   }

   public void setModule(String module) {
      this.module = module;
   }

   public String getJobId() {
      return this.jobId;
   }

   public void setJobId(String jobId) {
      this.jobId = jobId;
   }

   public String getErrorCode() {
      return this.errorCode;
   }

   public void setErrorCode(String errorCode) {
      this.errorCode = errorCode;
   }

   public List<Result> getResult() {
      return this.result;
   }

   public void setResult(List<Result> result) {
      this.result = result;
   }

   public Calendar getStartTime() {
      return this.startTime;
   }

   public void setStartTime(Calendar startTime) {
      this.startTime = startTime;
   }

   public String getMessage() {
      return this.message;
   }

   public void setMessage(String message) {
      this.message = message;
   }

   public Calendar getEndTime() {
      return this.endTime;
   }

   public void setEndTime(Calendar endTime) {
      this.endTime = endTime;
   }

   public StructType _getType() {
      return StructDefinitions.edgeJob;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("status", BindingsUtil.toDataValue(this.status, this._getType().getField("status")));
      structValue.setField("edgeId", BindingsUtil.toDataValue(this.edgeId, this._getType().getField("edgeId")));
      structValue.setField("module", BindingsUtil.toDataValue(this.module, this._getType().getField("module")));
      structValue.setField("jobId", BindingsUtil.toDataValue(this.jobId, this._getType().getField("jobId")));
      structValue.setField("errorCode", BindingsUtil.toDataValue(this.errorCode, this._getType().getField("errorCode")));
      structValue.setField("result", BindingsUtil.toDataValue(this.result, this._getType().getField("result")));
      structValue.setField("startTime", BindingsUtil.toDataValue(this.startTime, this._getType().getField("startTime")));
      structValue.setField("message", BindingsUtil.toDataValue(this.message, this._getType().getField("message")));
      structValue.setField("endTime", BindingsUtil.toDataValue(this.endTime, this._getType().getField("endTime")));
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
      return StructDefinitions.edgeJob;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static EdgeJob _newInstance(StructValue structValue) {
      return new EdgeJob(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.edgeJob.getName());
   }

   public static final class Builder {
      private String status;
      private String edgeId;
      private String module;
      private String jobId;
      private String errorCode;
      private List<Result> result;
      private Calendar startTime;
      private String message;
      private Calendar endTime;

      public EdgeJob.Builder setStatus(String status) {
         this.status = status;
         return this;
      }

      public EdgeJob.Builder setEdgeId(String edgeId) {
         this.edgeId = edgeId;
         return this;
      }

      public EdgeJob.Builder setModule(String module) {
         this.module = module;
         return this;
      }

      public EdgeJob.Builder setJobId(String jobId) {
         this.jobId = jobId;
         return this;
      }

      public EdgeJob.Builder setErrorCode(String errorCode) {
         this.errorCode = errorCode;
         return this;
      }

      public EdgeJob.Builder setResult(List<Result> result) {
         this.result = result;
         return this;
      }

      public EdgeJob.Builder setStartTime(Calendar startTime) {
         this.startTime = startTime;
         return this;
      }

      public EdgeJob.Builder setMessage(String message) {
         this.message = message;
         return this;
      }

      public EdgeJob.Builder setEndTime(Calendar endTime) {
         this.endTime = endTime;
         return this;
      }

      public EdgeJob build() {
         EdgeJob result = new EdgeJob();
         result.setStatus(this.status);
         result.setEdgeId(this.edgeId);
         result.setModule(this.module);
         result.setJobId(this.jobId);
         result.setErrorCode(this.errorCode);
         result.setResult(this.result);
         result.setStartTime(this.startTime);
         result.setMessage(this.message);
         result.setEndTime(this.endTime);
         return result;
      }
   }
}
