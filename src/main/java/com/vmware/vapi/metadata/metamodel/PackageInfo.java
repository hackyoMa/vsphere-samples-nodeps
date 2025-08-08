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

public final class PackageInfo implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String name;
   private Map<String, StructureInfo> structures;
   private Map<String, EnumerationInfo> enumerations;
   private Map<String, ServiceInfo> services;
   private Map<String, ElementMap> metadata;
   private String documentation;
   protected final StructValue __dynamicStructureFields;

   public PackageInfo() {
      this(createEmptyStructValue());
   }

   protected PackageInfo(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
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

   public Map<String, ServiceInfo> getServices() {
      return this.services;
   }

   public void setServices(Map<String, ServiceInfo> services) {
      this.services = services;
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
      return StructDefinitions.packageInfo;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("structures", BindingsUtil.toDataValue(this.structures, this._getType().getField("structures")));
      structValue.setField("enumerations", BindingsUtil.toDataValue(this.enumerations, this._getType().getField("enumerations")));
      structValue.setField("services", BindingsUtil.toDataValue(this.services, this._getType().getField("services")));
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
      return StructDefinitions.packageInfo;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static PackageInfo _newInstance(StructValue structValue) {
      return new PackageInfo(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.packageInfo.getName());
   }

   public static final class Builder {
      private String name;
      private Map<String, StructureInfo> structures;
      private Map<String, EnumerationInfo> enumerations;
      private Map<String, ServiceInfo> services;
      private Map<String, ElementMap> metadata;
      private String documentation;

      public Builder(String name, Map<String, StructureInfo> structures, Map<String, EnumerationInfo> enumerations, Map<String, ServiceInfo> services, Map<String, ElementMap> metadata, String documentation) {
         this.name = name;
         this.structures = structures;
         this.enumerations = enumerations;
         this.services = services;
         this.metadata = metadata;
         this.documentation = documentation;
      }

      public PackageInfo build() {
         PackageInfo result = new PackageInfo();
         result.setName(this.name);
         result.setStructures(this.structures);
         result.setEnumerations(this.enumerations);
         result.setServices(this.services);
         result.setMetadata(this.metadata);
         result.setDocumentation(this.documentation);
         return result;
      }
   }
}
