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

public final class Cluster implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   public static final String _TYPE_IDENTIFIER = "Cluster";
   public static final String CLUSTER_STATE_DEPLOYING = "DEPLOYING";
   public static final String CLUSTER_STATE_ADDING_HOSTS = "ADDING_HOSTS";
   public static final String CLUSTER_STATE_READY = "READY";
   public static final String CLUSTER_STATE_FAILED = "FAILED";
   private String clusterName;
   private List<AwsEsxHost> esxHostList;
   private String clusterId;
   private String clusterState;
   protected final StructValue __dynamicStructureFields;

   public Cluster() {
      this(createEmptyStructValue());
   }

   protected Cluster(StructValue __dynamicStructureFields) {
      this.clusterId = "Cluster";
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getClusterName() {
      return this.clusterName;
   }

   public void setClusterName(String clusterName) {
      this.clusterName = clusterName;
   }

   public List<AwsEsxHost> getEsxHostList() {
      return this.esxHostList;
   }

   public void setEsxHostList(List<AwsEsxHost> esxHostList) {
      this.esxHostList = esxHostList;
   }

   public String getClusterId() {
      return this.clusterId;
   }

   public void setClusterId(String clusterId) {
      this.clusterId = clusterId;
   }

   public String getClusterState() {
      return this.clusterState;
   }

   public void setClusterState(String clusterState) {
      this.clusterState = clusterState;
   }

   public StructType _getType() {
      return StructDefinitions.cluster;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("cluster_name", BindingsUtil.toDataValue(this.clusterName, this._getType().getField("cluster_name")));
      structValue.setField("esx_host_list", BindingsUtil.toDataValue(this.esxHostList, this._getType().getField("esx_host_list")));
      structValue.setField("cluster_id", BindingsUtil.toDataValue(this.clusterId, this._getType().getField("cluster_id")));
      structValue.setField("cluster_state", BindingsUtil.toDataValue(this.clusterState, this._getType().getField("cluster_state")));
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
      return StructDefinitions.cluster;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static Cluster _newInstance(StructValue structValue) {
      return new Cluster(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.cluster.getName());
   }

   public static final class Builder {
      private String clusterName;
      private List<AwsEsxHost> esxHostList;
      private String clusterId;
      private String clusterState;

      public Builder(String clusterId) {
         this.clusterId = clusterId;
      }

      public Cluster.Builder setClusterName(String clusterName) {
         this.clusterName = clusterName;
         return this;
      }

      public Cluster.Builder setEsxHostList(List<AwsEsxHost> esxHostList) {
         this.esxHostList = esxHostList;
         return this;
      }

      public Cluster.Builder setClusterState(String clusterState) {
         this.clusterState = clusterState;
         return this;
      }

      public Cluster build() {
         Cluster result = new Cluster();
         result.setClusterName(this.clusterName);
         result.setEsxHostList(this.esxHostList);
         result.setClusterId(this.clusterId);
         result.setClusterState(this.clusterState);
         return result;
      }
   }
}
