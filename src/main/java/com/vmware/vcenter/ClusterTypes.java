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

public interface ClusterTypes {
   String RESOURCE_TYPE = "ClusterComputeResource";

   public static final class Info implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String name;
      private String resourcePool;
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

      public String getResourcePool() {
         return this.resourcePool;
      }

      public void setResourcePool(String resourcePool) {
         this.resourcePool = resourcePool;
      }

      public StructType _getType() {
         return ClusterDefinitions.info;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("resource_pool", BindingsUtil.toDataValue(this.resourcePool, this._getType().getField("resource_pool")));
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
         return ClusterDefinitions.info;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ClusterTypes.Info _newInstance(StructValue structValue) {
         return new ClusterTypes.Info(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ClusterDefinitions.info.getName());
      }

      public static final class Builder {
         private String name;
         private String resourcePool;

         public Builder(String name, String resourcePool) {
            this.name = name;
            this.resourcePool = resourcePool;
         }

         public ClusterTypes.Info build() {
            ClusterTypes.Info result = new ClusterTypes.Info();
            result.setName(this.name);
            result.setResourcePool(this.resourcePool);
            return result;
         }
      }
   }

   public static final class Summary implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private String cluster;
      private String name;
      private boolean haEnabled;
      private boolean drsEnabled;
      protected final StructValue __dynamicStructureFields;

      public Summary() {
         this(createEmptyStructValue());
      }

      protected Summary(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public String getCluster() {
         return this.cluster;
      }

      public void setCluster(String cluster) {
         this.cluster = cluster;
      }

      public String getName() {
         return this.name;
      }

      public void setName(String name) {
         this.name = name;
      }

      public boolean getHaEnabled() {
         return this.haEnabled;
      }

      public void setHaEnabled(boolean haEnabled) {
         this.haEnabled = haEnabled;
      }

      public boolean getDrsEnabled() {
         return this.drsEnabled;
      }

      public void setDrsEnabled(boolean drsEnabled) {
         this.drsEnabled = drsEnabled;
      }

      public StructType _getType() {
         return ClusterDefinitions.summary;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("cluster", BindingsUtil.toDataValue(this.cluster, this._getType().getField("cluster")));
         structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
         structValue.setField("ha_enabled", BindingsUtil.toDataValue(this.haEnabled, this._getType().getField("ha_enabled")));
         structValue.setField("drs_enabled", BindingsUtil.toDataValue(this.drsEnabled, this._getType().getField("drs_enabled")));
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
         return ClusterDefinitions.summary;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ClusterTypes.Summary _newInstance(StructValue structValue) {
         return new ClusterTypes.Summary(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ClusterDefinitions.summary.getName());
      }

      public static final class Builder {
         private String cluster;
         private String name;
         private boolean haEnabled;
         private boolean drsEnabled;

         public Builder(String cluster, String name, boolean haEnabled, boolean drsEnabled) {
            this.cluster = cluster;
            this.name = name;
            this.haEnabled = haEnabled;
            this.drsEnabled = drsEnabled;
         }

         public ClusterTypes.Summary build() {
            ClusterTypes.Summary result = new ClusterTypes.Summary();
            result.setCluster(this.cluster);
            result.setName(this.name);
            result.setHaEnabled(this.haEnabled);
            result.setDrsEnabled(this.drsEnabled);
            return result;
         }
      }
   }

   public static final class FilterSpec implements Serializable, StaticStructure {
      private static final long serialVersionUID = 1L;
      private Set<String> clusters;
      private Set<String> names;
      private Set<String> folders;
      private Set<String> datacenters;
      protected final StructValue __dynamicStructureFields;

      public FilterSpec() {
         this(createEmptyStructValue());
      }

      protected FilterSpec(StructValue __dynamicStructureFields) {
         Validate.notNull(__dynamicStructureFields);
         this.__dynamicStructureFields = __dynamicStructureFields;
      }

      public Set<String> getClusters() {
         return this.clusters;
      }

      public void setClusters(Set<String> clusters) {
         this.clusters = clusters;
      }

      public Set<String> getNames() {
         return this.names;
      }

      public void setNames(Set<String> names) {
         this.names = names;
      }

      public Set<String> getFolders() {
         return this.folders;
      }

      public void setFolders(Set<String> folders) {
         this.folders = folders;
      }

      public Set<String> getDatacenters() {
         return this.datacenters;
      }

      public void setDatacenters(Set<String> datacenters) {
         this.datacenters = datacenters;
      }

      public StructType _getType() {
         return ClusterDefinitions.filterSpec;
      }

      public StructValue _getDataValue() {
         StructValue dataValue = this.__dynamicStructureFields.copy();
         this._updateDataValue(dataValue);
         return dataValue;
      }

      protected void _updateDataValue(StructValue structValue) {
         structValue.setField("clusters", BindingsUtil.toDataValue(this.clusters, this._getType().getField("clusters")));
         structValue.setField("names", BindingsUtil.toDataValue(this.names, this._getType().getField("names")));
         structValue.setField("folders", BindingsUtil.toDataValue(this.folders, this._getType().getField("folders")));
         structValue.setField("datacenters", BindingsUtil.toDataValue(this.datacenters, this._getType().getField("datacenters")));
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
         return ClusterDefinitions.filterSpec;
      }

      public String _getCanonicalName() {
         return this.__dynamicStructureFields.getName();
      }

      public static String _getCanonicalTypeName() {
         return _getClassType().getName();
      }

      public static ClusterTypes.FilterSpec _newInstance(StructValue structValue) {
         return new ClusterTypes.FilterSpec(structValue);
      }

      private static StructValue createEmptyStructValue() {
         return new StructValue(ClusterDefinitions.filterSpec.getName());
      }

      public static final class Builder {
         private Set<String> clusters;
         private Set<String> names;
         private Set<String> folders;
         private Set<String> datacenters;

         public ClusterTypes.FilterSpec.Builder setClusters(Set<String> clusters) {
            this.clusters = clusters;
            return this;
         }

         public ClusterTypes.FilterSpec.Builder setNames(Set<String> names) {
            this.names = names;
            return this;
         }

         public ClusterTypes.FilterSpec.Builder setFolders(Set<String> folders) {
            this.folders = folders;
            return this;
         }

         public ClusterTypes.FilterSpec.Builder setDatacenters(Set<String> datacenters) {
            this.datacenters = datacenters;
            return this;
         }

         public ClusterTypes.FilterSpec build() {
            ClusterTypes.FilterSpec result = new ClusterTypes.FilterSpec();
            result.setClusters(this.clusters);
            result.setNames(this.names);
            result.setFolders(this.folders);
            result.setDatacenters(this.datacenters);
            return result;
         }
      }
   }
}
