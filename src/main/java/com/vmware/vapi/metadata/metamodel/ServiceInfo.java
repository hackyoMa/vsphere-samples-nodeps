package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class ServiceInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String name;
   private Map<String, OperationInfo> operations;
   private Map<String, StructureInfo> structures;
   private Map<String, EnumerationInfo> enumerations;
   private Map<String, ConstantInfo> constants;
   private Map<String, ElementMap> metadata;
   private String documentation;
   protected final StructValue __dynamicStructureFields;

   public ServiceInfo() {
      this(createEmptyStructValue());
   }

   protected ServiceInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Map<String, OperationInfo> getOperations() {
      return this.operations;
   }

   public void setOperations(Map<String, OperationInfo> operations) {
      this.operations = operations;
   }

   public Map<String, StructureInfo> getStructures() {
      return this.structures;
   }

   public void setStructures(Map<String, StructureInfo> structures) {
      this.structures = structures;
   }

   public Map<String, EnumerationInfo> getEnumerations() {
      return this.enumerations;
   }

   public void setEnumerations(Map<String, EnumerationInfo> enumerations) {
      this.enumerations = enumerations;
   }

   public Map<String, ConstantInfo> getConstants() {
      return this.constants;
   }

   public void setConstants(Map<String, ConstantInfo> constants) {
      this.constants = constants;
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
      return StructDefinitions.serviceInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("operations", BindingsUtil.toDataValue(this.operations, this._getType().getField("operations")));
      structValue.setField("structures", BindingsUtil.toDataValue(this.structures, this._getType().getField("structures")));
      structValue.setField("enumerations", BindingsUtil.toDataValue(this.enumerations, this._getType().getField("enumerations")));
      structValue.setField("constants", BindingsUtil.toDataValue(this.constants, this._getType().getField("constants")));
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
      return StructDefinitions.serviceInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static ServiceInfo _newInstance(StructValue structValue) {
      return new ServiceInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.serviceInfo.getName());
   }

   public static final class Builder {
      private String name;
      private Map<String, OperationInfo> operations;
      private Map<String, StructureInfo> structures;
      private Map<String, EnumerationInfo> enumerations;
      private Map<String, ConstantInfo> constants;
      private Map<String, ElementMap> metadata;
      private String documentation;

      public Builder(String name, Map<String, OperationInfo> operations, Map<String, StructureInfo> structures, Map<String, EnumerationInfo> enumerations, Map<String, ConstantInfo> constants, Map<String, ElementMap> metadata, String documentation) {
         this.name = name;
         this.operations = operations;
         this.structures = structures;
         this.enumerations = enumerations;
         this.constants = constants;
         this.metadata = metadata;
         this.documentation = documentation;
      }

      public ServiceInfo build() {
         ServiceInfo result = new ServiceInfo();
         result.setName(this.name);
         result.setOperations(this.operations);
         result.setStructures(this.structures);
         result.setEnumerations(this.enumerations);
         result.setConstants(this.constants);
         result.setMetadata(this.metadata);
         result.setDocumentation(this.documentation);
         return result;
      }
   }
}
