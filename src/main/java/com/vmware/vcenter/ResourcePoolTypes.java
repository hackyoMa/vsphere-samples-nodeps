package com.vmware.vcenter;

import com.vmware.vapi.bindings.StaticStructure;
import com.vmware.vapi.bindings.Structure;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.client.exception.BindingsException;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.BindingsUtil;
import java.io.Serializable;
import java.util.Set;
import org.apache.commons.lang.Validate;

public interface ResourcePoolTypes {
   String RESOURCE_TYPE = "ResourcePool";

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String resourcePool;
      private String name;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getResourcePool() {
         return this.resourcePool;
      }

      public void setResourcePool(String resourcePool) {
         this.resourcePool = resourcePool;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public StructType _getType() {
         return ResourcePoolDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("resource_pool", BindingsUtil.toDataValue(this.resourcePool, this._getType().getField("resource_pool")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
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
         return ResourcePoolDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ResourcePoolTypes.Summary _newInstance(StructValue structValue) {
         return new ResourcePoolTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ResourcePoolDefinitions.summary.getName());
      }

      public static final class Builder {
         private String resourcePool;
         private String name;

         public Builder(String resourcePool, String name) {
            this.resourcePool = resourcePool;
            this.name = name;
         }

         public ResourcePoolTypes.Summary build() {
            ResourcePoolTypes.Summary result = new ResourcePoolTypes.Summary();
            result.setResourcePool(this.resourcePool);
            result.setName(this.name);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> resourcePools;
      private Set<String> names;
      private Set<String> parentResourcePools;
      private Set<String> datacenters;
      private Set<String> hosts;
      private Set<String> clusters;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getResourcePools() {
         return this.resourcePools;
      }

      public void setResourcePools(Set<String> resourcePools) {
         this.resourcePools = resourcePools;
      }

      public Set<String> getNames() {
         return this.names;
      }

      public void setNames(Set<String> names) {
         this.names = names;
      }

      public Set<String> getParentResourcePools() {
         return this.parentResourcePools;
      }

      public void setParentResourcePools(Set<String> parentResourcePools) {
         this.parentResourcePools = parentResourcePools;
      }

      public Set<String> getDatacenters() {
         return this.datacenters;
      }

      public void setDatacenters(Set<String> datacenters) {
         this.datacenters = datacenters;
      }

      public Set<String> getHosts() {
         return this.hosts;
      }

      public void setHosts(Set<String> hosts) {
         this.hosts = hosts;
      }

      public Set<String> getClusters() {
         return this.clusters;
      }

      public void setClusters(Set<String> clusters) {
         this.clusters = clusters;
      }

      public StructType _getType() {
         return ResourcePoolDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("resource_pools", BindingsUtil.toDataValue(this.resourcePools, this._getType().getField("resource_pools")));
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("parent_resource_pools", BindingsUtil.toDataValue(this.parentResourcePools, this._getType().getField("parent_resource_pools")));
         structValue.setField("datacenters", BindingsUtil.toDataValue(this.datacenters, this._getType().getField("datacenters")));
         structValue.setField("hosts", BindingsUtil.toDataValue(this.hosts, this._getType().getField("hosts")));
         structValue.setField("clusters", BindingsUtil.toDataValue(this.clusters, this._getType().getField("clusters")));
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
         return ResourcePoolDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ResourcePoolTypes.FilterSpec _newInstance(StructValue structValue) {
         return new ResourcePoolTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ResourcePoolDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> resourcePools;
         private Set<String> names;
         private Set<String> parentResourcePools;
         private Set<String> datacenters;
         private Set<String> hosts;
         private Set<String> clusters;

         public ResourcePoolTypes.FilterSpec.Builder setResourcePools(Set<String> resourcePools) {
            this.resourcePools = resourcePools;
            return this;
         }

         public ResourcePoolTypes.FilterSpec.Builder setNames(Set<String> names) {
            this.names = names;
            return this;
         }

         public ResourcePoolTypes.FilterSpec.Builder setParentResourcePools(Set<String> parentResourcePools) {
            this.parentResourcePools = parentResourcePools;
            return this;
         }

         public ResourcePoolTypes.FilterSpec.Builder setDatacenters(Set<String> datacenters) {
            this.datacenters = datacenters;
            return this;
         }

         public ResourcePoolTypes.FilterSpec.Builder setHosts(Set<String> hosts) {
            this.hosts = hosts;
            return this;
         }

         public ResourcePoolTypes.FilterSpec.Builder setClusters(Set<String> clusters) {
            this.clusters = clusters;
            return this;
         }

         public ResourcePoolTypes.FilterSpec build() {
            ResourcePoolTypes.FilterSpec result = new ResourcePoolTypes.FilterSpec();
            result.setResourcePools(this.resourcePools);
            result.setNames(this.names);
            result.setParentResourcePools(this.parentResourcePools);
            result.setDatacenters(this.datacenters);
            result.setHosts(this.hosts);
            result.setClusters(this.clusters);
            return result;
         }
      }
   }

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private Set<String> resourcePools;
      protected final StructValue __dynamicStructureFields;

      public Info() {
         this(createEmptyStructValue());
      }

      protected Info(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public Set<String> getResourcePools() {
         return this.resourcePools;
      }

      public void setResourcePools(Set<String> resourcePools) {
         this.resourcePools = resourcePools;
      }

      public StructType _getType() {
         return ResourcePoolDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("resource_pools", BindingsUtil.toDataValue(this.resourcePools, this._getType().getField("resource_pools")));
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
         return ResourcePoolDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ResourcePoolTypes.Info _newInstance(StructValue structValue) {
         return new ResourcePoolTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ResourcePoolDefinitions.info.getName());
      }

      public static final class Builder {
         private String name;
         private Set<String> resourcePools;

         public Builder(String name, Set<String> resourcePools) {
            this.name = name;
            this.resourcePools = resourcePools;
         }

         public ResourcePoolTypes.Info build() {
            ResourcePoolTypes.Info result = new ResourcePoolTypes.Info();
            result.setName(this.name);
            result.setResourcePools(this.resourcePools);
            return result;
         }
      }
   }
}
