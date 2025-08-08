package com.vmware.vcenter.storage;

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

public interface PoliciesTypes {
   String RESOURCE_TYPE = "com.vmware.vcenter.StoragePolicy";

   public static final class CompatibilityInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private List<PoliciesTypes.CompatibleDatastoreInfo> compatibleDatastores;
      protected final StructValue __dynamicStructureFields;

      public CompatibilityInfo() {
         this(createEmptyStructValue());
      }

      protected CompatibilityInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public List<PoliciesTypes.CompatibleDatastoreInfo> getCompatibleDatastores() {
         return this.compatibleDatastores;
      }

      public void setCompatibleDatastores(List<PoliciesTypes.CompatibleDatastoreInfo> compatibleDatastores) {
         this.compatibleDatastores = compatibleDatastores;
      }

      public StructType _getType() {
         return PoliciesDefinitions.compatibilityInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("compatible_datastores", BindingsUtil.toDataValue(this.compatibleDatastores, this._getType().getField("compatible_datastores")));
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
         return PoliciesDefinitions.compatibilityInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PoliciesTypes.CompatibilityInfo _newInstance(StructValue structValue) {
         return new PoliciesTypes.CompatibilityInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PoliciesDefinitions.compatibilityInfo.getName());
      }

      public static final class Builder {
         private List<PoliciesTypes.CompatibleDatastoreInfo> compatibleDatastores;

         public Builder(List<PoliciesTypes.CompatibleDatastoreInfo> compatibleDatastores) {
            this.compatibleDatastores = compatibleDatastores;
         }

         public PoliciesTypes.CompatibilityInfo build() {
            PoliciesTypes.CompatibilityInfo result = new PoliciesTypes.CompatibilityInfo();
            result.setCompatibleDatastores(this.compatibleDatastores);
            return result;
         }
      }
   }

   public static final class CompatibleDatastoreInfo implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String datastore;
      protected final StructValue __dynamicStructureFields;

      public CompatibleDatastoreInfo() {
         this(createEmptyStructValue());
      }

      protected CompatibleDatastoreInfo(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getDatastore() {
         return this.datastore;
      }

      public void setDatastore(String datastore) {
         this.datastore = datastore;
      }

      public StructType _getType() {
         return PoliciesDefinitions.compatibleDatastoreInfo;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("datastore", BindingsUtil.toDataValue(this.datastore, this._getType().getField("datastore")));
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
         return PoliciesDefinitions.compatibleDatastoreInfo;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PoliciesTypes.CompatibleDatastoreInfo _newInstance(StructValue structValue) {
         return new PoliciesTypes.CompatibleDatastoreInfo(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PoliciesDefinitions.compatibleDatastoreInfo.getName());
      }

      public static final class Builder {
         private String datastore;

         public Builder(String datastore) {
            this.datastore = datastore;
         }

         public PoliciesTypes.CompatibleDatastoreInfo build() {
            PoliciesTypes.CompatibleDatastoreInfo result = new PoliciesTypes.CompatibleDatastoreInfo();
            result.setDatastore(this.datastore);
            return result;
         }
      }
   }

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String policy;
      private String name;
      private String description;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getPolicy() {
         return this.policy;
      }

      public void setPolicy(String policy) {
         this.policy = policy;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public String getDescription() {
         return this.description;
      }

      public void setDescription(String description) {
         this.description = description;
      }

      public StructType _getType() {
         return PoliciesDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("policy", BindingsUtil.toDataValue(this.policy, this._getType().getField("policy")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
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
         return PoliciesDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PoliciesTypes.Summary _newInstance(StructValue structValue) {
         return new PoliciesTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PoliciesDefinitions.summary.getName());
      }

      public static final class Builder {
         private String policy;
         private String name;
         private String description;

         public Builder(String policy, String name, String description) {
            this.policy = policy;
            this.name = name;
            this.description = description;
         }

         public PoliciesTypes.Summary build() {
            PoliciesTypes.Summary result = new PoliciesTypes.Summary();
            result.setPolicy(this.policy);
            result.setName(this.name);
            result.setDescription(this.description);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> policies;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getPolicies() {
         return this.policies;
      }

      public void setPolicies(Set<String> policies) {
         this.policies = policies;
      }

      public StructType _getType() {
         return PoliciesDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("policies", BindingsUtil.toDataValue(this.policies, this._getType().getField("policies")));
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
         return PoliciesDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static PoliciesTypes.FilterSpec _newInstance(StructValue structValue) {
         return new PoliciesTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(PoliciesDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> policies;

         public PoliciesTypes.FilterSpec.Builder setPolicies(Set<String> policies) {
            this.policies = policies;
            return this;
         }

         public PoliciesTypes.FilterSpec build() {
            PoliciesTypes.FilterSpec result = new PoliciesTypes.FilterSpec();
            result.setPolicies(this.policies);
            return result;
         }
      }
   }
}
