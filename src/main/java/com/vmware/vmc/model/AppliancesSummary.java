package com.vmware.vmc.model;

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

public final class AppliancesSummary implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String dataStoreMoidOfActiveVse;
   private Boolean enableFips;
   private String hostNameOfActiveVse;
   private String vmBuildInfo;
   private Boolean deployAppliances;
   private String communicationChannel;
   private String vmNameOfActiveVse;
   private Long numberOfDeployedVms;
   private String resourcePoolMoidOfActiveVse;
   private String dataStoreNameOfActiveVse;
   private String vmMoidOfActiveVse;
   private Long statusFromVseUpdatedOn;
   private String fqdn;
   private String applianceSize;
   private String resourcePoolNameOfActiveVse;
   private Long activeVseHaIndex;
   private String vmVersion;
   private String hostMoidOfActiveVse;
   protected final StructValue __dynamicStructureFields;

   public AppliancesSummary() {
      this(createEmptyStructValue());
   }

   protected AppliancesSummary(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getDataStoreMoidOfActiveVse() {
      return this.dataStoreMoidOfActiveVse;
   }

   public void setDataStoreMoidOfActiveVse(String dataStoreMoidOfActiveVse) {
      this.dataStoreMoidOfActiveVse = dataStoreMoidOfActiveVse;
   }

   public Boolean getEnableFips() {
      return this.enableFips;
   }

   public void setEnableFips(Boolean enableFips) {
      this.enableFips = enableFips;
   }

   public String getHostNameOfActiveVse() {
      return this.hostNameOfActiveVse;
   }

   public void setHostNameOfActiveVse(String hostNameOfActiveVse) {
      this.hostNameOfActiveVse = hostNameOfActiveVse;
   }

   public String getVmBuildInfo() {
      return this.vmBuildInfo;
   }

   public void setVmBuildInfo(String vmBuildInfo) {
      this.vmBuildInfo = vmBuildInfo;
   }

   public Boolean getDeployAppliances() {
      return this.deployAppliances;
   }

   public void setDeployAppliances(Boolean deployAppliances) {
      this.deployAppliances = deployAppliances;
   }

   public String getCommunicationChannel() {
      return this.communicationChannel;
   }

   public void setCommunicationChannel(String communicationChannel) {
      this.communicationChannel = communicationChannel;
   }

   public String getVmNameOfActiveVse() {
      return this.vmNameOfActiveVse;
   }

   public void setVmNameOfActiveVse(String vmNameOfActiveVse) {
      this.vmNameOfActiveVse = vmNameOfActiveVse;
   }

   public Long getNumberOfDeployedVms() {
      return this.numberOfDeployedVms;
   }

   public void setNumberOfDeployedVms(Long numberOfDeployedVms) {
      this.numberOfDeployedVms = numberOfDeployedVms;
   }

   public String getResourcePoolMoidOfActiveVse() {
      return this.resourcePoolMoidOfActiveVse;
   }

   public void setResourcePoolMoidOfActiveVse(String resourcePoolMoidOfActiveVse) {
      this.resourcePoolMoidOfActiveVse = resourcePoolMoidOfActiveVse;
   }

   public String getDataStoreNameOfActiveVse() {
      return this.dataStoreNameOfActiveVse;
   }

   public void setDataStoreNameOfActiveVse(String dataStoreNameOfActiveVse) {
      this.dataStoreNameOfActiveVse = dataStoreNameOfActiveVse;
   }

   public String getVmMoidOfActiveVse() {
      return this.vmMoidOfActiveVse;
   }

   public void setVmMoidOfActiveVse(String vmMoidOfActiveVse) {
      this.vmMoidOfActiveVse = vmMoidOfActiveVse;
   }

   public Long getStatusFromVseUpdatedOn() {
      return this.statusFromVseUpdatedOn;
   }

   public void setStatusFromVseUpdatedOn(Long statusFromVseUpdatedOn) {
      this.statusFromVseUpdatedOn = statusFromVseUpdatedOn;
   }

   public String getFqdn() {
      return this.fqdn;
   }

   public void setFqdn(String fqdn) {
      this.fqdn = fqdn;
   }

   public String getApplianceSize() {
      return this.applianceSize;
   }

   public void setApplianceSize(String applianceSize) {
      this.applianceSize = applianceSize;
   }

   public String getResourcePoolNameOfActiveVse() {
      return this.resourcePoolNameOfActiveVse;
   }

   public void setResourcePoolNameOfActiveVse(String resourcePoolNameOfActiveVse) {
      this.resourcePoolNameOfActiveVse = resourcePoolNameOfActiveVse;
   }

   public Long getActiveVseHaIndex() {
      return this.activeVseHaIndex;
   }

   public void setActiveVseHaIndex(Long activeVseHaIndex) {
      this.activeVseHaIndex = activeVseHaIndex;
   }

   public String getVmVersion() {
      return this.vmVersion;
   }

   public void setVmVersion(String vmVersion) {
      this.vmVersion = vmVersion;
   }

   public String getHostMoidOfActiveVse() {
      return this.hostMoidOfActiveVse;
   }

   public void setHostMoidOfActiveVse(String hostMoidOfActiveVse) {
      this.hostMoidOfActiveVse = hostMoidOfActiveVse;
   }

   public StructType _getType() {
      return StructDefinitions.appliancesSummary;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("dataStoreMoidOfActiveVse", BindingsUtil.toDataValue(this.dataStoreMoidOfActiveVse, this._getType().getField("dataStoreMoidOfActiveVse")));
      structValue.setField("enableFips", BindingsUtil.toDataValue(this.enableFips, this._getType().getField("enableFips")));
      structValue.setField("hostNameOfActiveVse", BindingsUtil.toDataValue(this.hostNameOfActiveVse, this._getType().getField("hostNameOfActiveVse")));
      structValue.setField("vmBuildInfo", BindingsUtil.toDataValue(this.vmBuildInfo, this._getType().getField("vmBuildInfo")));
      structValue.setField("deployAppliances", BindingsUtil.toDataValue(this.deployAppliances, this._getType().getField("deployAppliances")));
      structValue.setField("communicationChannel", BindingsUtil.toDataValue(this.communicationChannel, this._getType().getField("communicationChannel")));
      structValue.setField("vmNameOfActiveVse", BindingsUtil.toDataValue(this.vmNameOfActiveVse, this._getType().getField("vmNameOfActiveVse")));
      structValue.setField("numberOfDeployedVms", BindingsUtil.toDataValue(this.numberOfDeployedVms, this._getType().getField("numberOfDeployedVms")));
      structValue.setField("resourcePoolMoidOfActiveVse", BindingsUtil.toDataValue(this.resourcePoolMoidOfActiveVse, this._getType().getField("resourcePoolMoidOfActiveVse")));
      structValue.setField("dataStoreNameOfActiveVse", BindingsUtil.toDataValue(this.dataStoreNameOfActiveVse, this._getType().getField("dataStoreNameOfActiveVse")));
      structValue.setField("vmMoidOfActiveVse", BindingsUtil.toDataValue(this.vmMoidOfActiveVse, this._getType().getField("vmMoidOfActiveVse")));
      structValue.setField("statusFromVseUpdatedOn", BindingsUtil.toDataValue(this.statusFromVseUpdatedOn, this._getType().getField("statusFromVseUpdatedOn")));
      structValue.setField("fqdn", BindingsUtil.toDataValue(this.fqdn, this._getType().getField("fqdn")));
      structValue.setField("applianceSize", BindingsUtil.toDataValue(this.applianceSize, this._getType().getField("applianceSize")));
      structValue.setField("resourcePoolNameOfActiveVse", BindingsUtil.toDataValue(this.resourcePoolNameOfActiveVse, this._getType().getField("resourcePoolNameOfActiveVse")));
      structValue.setField("activeVseHaIndex", BindingsUtil.toDataValue(this.activeVseHaIndex, this._getType().getField("activeVseHaIndex")));
      structValue.setField("vmVersion", BindingsUtil.toDataValue(this.vmVersion, this._getType().getField("vmVersion")));
      structValue.setField("hostMoidOfActiveVse", BindingsUtil.toDataValue(this.hostMoidOfActiveVse, this._getType().getField("hostMoidOfActiveVse")));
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
      return StructDefinitions.appliancesSummary;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static AppliancesSummary _newInstance(StructValue structValue) {
      return new AppliancesSummary(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.appliancesSummary.getName());
   }

   public static final class Builder {
      private String dataStoreMoidOfActiveVse;
      private Boolean enableFips;
      private String hostNameOfActiveVse;
      private String vmBuildInfo;
      private Boolean deployAppliances;
      private String communicationChannel;
      private String vmNameOfActiveVse;
      private Long numberOfDeployedVms;
      private String resourcePoolMoidOfActiveVse;
      private String dataStoreNameOfActiveVse;
      private String vmMoidOfActiveVse;
      private Long statusFromVseUpdatedOn;
      private String fqdn;
      private String applianceSize;
      private String resourcePoolNameOfActiveVse;
      private Long activeVseHaIndex;
      private String vmVersion;
      private String hostMoidOfActiveVse;

      public AppliancesSummary.Builder setDataStoreMoidOfActiveVse(String dataStoreMoidOfActiveVse) {
         this.dataStoreMoidOfActiveVse = dataStoreMoidOfActiveVse;
         return this;
      }

      public AppliancesSummary.Builder setEnableFips(Boolean enableFips) {
         this.enableFips = enableFips;
         return this;
      }

      public AppliancesSummary.Builder setHostNameOfActiveVse(String hostNameOfActiveVse) {
         this.hostNameOfActiveVse = hostNameOfActiveVse;
         return this;
      }

      public AppliancesSummary.Builder setVmBuildInfo(String vmBuildInfo) {
         this.vmBuildInfo = vmBuildInfo;
         return this;
      }

      public AppliancesSummary.Builder setDeployAppliances(Boolean deployAppliances) {
         this.deployAppliances = deployAppliances;
         return this;
      }

      public AppliancesSummary.Builder setCommunicationChannel(String communicationChannel) {
         this.communicationChannel = communicationChannel;
         return this;
      }

      public AppliancesSummary.Builder setVmNameOfActiveVse(String vmNameOfActiveVse) {
         this.vmNameOfActiveVse = vmNameOfActiveVse;
         return this;
      }

      public AppliancesSummary.Builder setNumberOfDeployedVms(Long numberOfDeployedVms) {
         this.numberOfDeployedVms = numberOfDeployedVms;
         return this;
      }

      public AppliancesSummary.Builder setResourcePoolMoidOfActiveVse(String resourcePoolMoidOfActiveVse) {
         this.resourcePoolMoidOfActiveVse = resourcePoolMoidOfActiveVse;
         return this;
      }

      public AppliancesSummary.Builder setDataStoreNameOfActiveVse(String dataStoreNameOfActiveVse) {
         this.dataStoreNameOfActiveVse = dataStoreNameOfActiveVse;
         return this;
      }

      public AppliancesSummary.Builder setVmMoidOfActiveVse(String vmMoidOfActiveVse) {
         this.vmMoidOfActiveVse = vmMoidOfActiveVse;
         return this;
      }

      public AppliancesSummary.Builder setStatusFromVseUpdatedOn(Long statusFromVseUpdatedOn) {
         this.statusFromVseUpdatedOn = statusFromVseUpdatedOn;
         return this;
      }

      public AppliancesSummary.Builder setFqdn(String fqdn) {
         this.fqdn = fqdn;
         return this;
      }

      public AppliancesSummary.Builder setApplianceSize(String applianceSize) {
         this.applianceSize = applianceSize;
         return this;
      }

      public AppliancesSummary.Builder setResourcePoolNameOfActiveVse(String resourcePoolNameOfActiveVse) {
         this.resourcePoolNameOfActiveVse = resourcePoolNameOfActiveVse;
         return this;
      }

      public AppliancesSummary.Builder setActiveVseHaIndex(Long activeVseHaIndex) {
         this.activeVseHaIndex = activeVseHaIndex;
         return this;
      }

      public AppliancesSummary.Builder setVmVersion(String vmVersion) {
         this.vmVersion = vmVersion;
         return this;
      }

      public AppliancesSummary.Builder setHostMoidOfActiveVse(String hostMoidOfActiveVse) {
         this.hostMoidOfActiveVse = hostMoidOfActiveVse;
         return this;
      }

      public AppliancesSummary build() {
         AppliancesSummary result = new AppliancesSummary();
         result.setDataStoreMoidOfActiveVse(this.dataStoreMoidOfActiveVse);
         result.setEnableFips(this.enableFips);
         result.setHostNameOfActiveVse(this.hostNameOfActiveVse);
         result.setVmBuildInfo(this.vmBuildInfo);
         result.setDeployAppliances(this.deployAppliances);
         result.setCommunicationChannel(this.communicationChannel);
         result.setVmNameOfActiveVse(this.vmNameOfActiveVse);
         result.setNumberOfDeployedVms(this.numberOfDeployedVms);
         result.setResourcePoolMoidOfActiveVse(this.resourcePoolMoidOfActiveVse);
         result.setDataStoreNameOfActiveVse(this.dataStoreNameOfActiveVse);
         result.setVmMoidOfActiveVse(this.vmMoidOfActiveVse);
         result.setStatusFromVseUpdatedOn(this.statusFromVseUpdatedOn);
         result.setFqdn(this.fqdn);
         result.setApplianceSize(this.applianceSize);
         result.setResourcePoolNameOfActiveVse(this.resourcePoolNameOfActiveVse);
         result.setActiveVseHaIndex(this.activeVseHaIndex);
         result.setVmVersion(this.vmVersion);
         result.setHostMoidOfActiveVse(this.hostMoidOfActiveVse);
         return result;
      }
   }
}
