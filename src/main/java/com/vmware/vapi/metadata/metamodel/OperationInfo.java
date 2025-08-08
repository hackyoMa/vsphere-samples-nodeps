package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.StaticStructure;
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

public final class OperationInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String name;
   private List<FieldInfo> params;
   private OperationResultInfo output;
   private List<ErrorInfo> errors;
   private Map<String, ElementMap> metadata;
   private String documentation;
   protected final StructValue __dynamicStructureFields;

   public OperationInfo() {
      this(createEmptyStructValue());
   }

   protected OperationInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public List<FieldInfo> getParams() {
      return this.params;
   }

   public void setParams(List<FieldInfo> params) {
      this.params = params;
   }

   public OperationResultInfo getOutput() {
      return this.output;
   }

   public void setOutput(OperationResultInfo output) {
      this.output = output;
   }

   public List<ErrorInfo> getErrors() {
      return this.errors;
   }

   public void setErrors(List<ErrorInfo> errors) {
      this.errors = errors;
   }

   public Map<String, ElementMap> getMetadata() {
      return this.metadata;
   }

   public void setMetadata(Map<String, ElementMap> metadata) {
      this.metadata = metadata;
   }

   public String getDocumentation() {
      return this.documentation;
   }

   public void setDocumentation(String documentation) {
      this.documentation = documentation;
   }

   public StructType _getType() {
      return StructDefinitions.operationInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("params", BindingsUtil.toDataValue(this.params, this._getType().getField("params")));
      structValue.setField("output", BindingsUtil.toDataValue(this.output, this._getType().getField("output")));
      structValue.setField("errors", BindingsUtil.toDataValue(this.errors, this._getType().getField("errors")));
      structValue.setField("metadata", BindingsUtil.toDataValue(this.metadata, this._getType().getField("metadata")));
      structValue.setField("documentation", BindingsUtil.toDataValue(this.documentation, this._getType().getField("documentation")));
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

   public boolean _hasTypeNameOf(Class<? extends com.vmware.vapi.bindings.Structure> clazz) {
      return BindingsUtil.hasTypeNameOf(this.__dynamicStructureFields, clazz);
   }

   public <T extends com.vmware.vapi.bindings.Structure> T _convertTo(Class<T> clazz) {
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
      return StructDefinitions.operationInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static OperationInfo _newInstance(StructValue structValue) {
      return new OperationInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.operationInfo.getName());
   }

   public static final class Builder {
      private String name;
      private List<FieldInfo> params;
      private OperationResultInfo output;
      private List<ErrorInfo> errors;
      private Map<String, ElementMap> metadata;
      private String documentation;

      public Builder(String name, List<FieldInfo> params, OperationResultInfo output, List<ErrorInfo> errors, Map<String, ElementMap> metadata, String documentation) {
         this.name = name;
         this.params = params;
         this.output = output;
         this.errors = errors;
         this.metadata = metadata;
         this.documentation = documentation;
      }

      public OperationInfo build() {
         OperationInfo result = new OperationInfo();
         result.setName(this.name);
         result.setParams(this.params);
         result.setOutput(this.output);
         result.setErrors(this.errors);
         result.setMetadata(this.metadata);
         result.setDocumentation(this.documentation);
         return result;
      }
   }
}
