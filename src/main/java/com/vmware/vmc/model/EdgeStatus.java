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

public final class EdgeStatus implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean preRulesExists;
   private List<FeatureStatus> featureStatuses;
   private Long timestamp;
   private String publishStatus;
   private Long lastPublishedPreRulesGenerationNumber;
   private Long version;
   private List<EdgeVmStatus> edgeVmStatus;
   private Long activeVseHaIndex;
   private String systemStatus;
   private Long haVnicInUse;
   private String edgeStatus;
   protected final StructValue __dynamicStructureFields;

   public EdgeStatus() {
      this(createEmptyStructValue());
   }

   protected EdgeStatus(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getPreRulesExists() {
      return this.preRulesExists;
   }

   public void setPreRulesExists(Boolean preRulesExists) {
      this.preRulesExists = preRulesExists;
   }

   public List<FeatureStatus> getFeatureStatuses() {
      return this.featureStatuses;
   }

   public void setFeatureStatuses(List<FeatureStatus> featureStatuses) {
      this.featureStatuses = featureStatuses;
   }

   public Long getTimestamp() {
      return this.timestamp;
   }

   public void setTimestamp(Long timestamp) {
      this.timestamp = timestamp;
   }

   public String getPublishStatus() {
      return this.publishStatus;
   }

   public void setPublishStatus(String publishStatus) {
      this.publishStatus = publishStatus;
   }

   public Long getLastPublishedPreRulesGenerationNumber() {
      return this.lastPublishedPreRulesGenerationNumber;
   }

   public void setLastPublishedPreRulesGenerationNumber(Long lastPublishedPreRulesGenerationNumber) {
      this.lastPublishedPreRulesGenerationNumber = lastPublishedPreRulesGenerationNumber;
   }

   public Long getVersion() {
      return this.version;
   }

   public void setVersion(Long version) {
      this.version = version;
   }

   public List<EdgeVmStatus> getEdgeVmStatus() {
      return this.edgeVmStatus;
   }

   public void setEdgeVmStatus(List<EdgeVmStatus> edgeVmStatus) {
      this.edgeVmStatus = edgeVmStatus;
   }

   public Long getActiveVseHaIndex() {
      return this.activeVseHaIndex;
   }

   public void setActiveVseHaIndex(Long activeVseHaIndex) {
      this.activeVseHaIndex = activeVseHaIndex;
   }

   public String getSystemStatus() {
      return this.systemStatus;
   }

   public void setSystemStatus(String systemStatus) {
      this.systemStatus = systemStatus;
   }

   public Long getHaVnicInUse() {
      return this.haVnicInUse;
   }

   public void setHaVnicInUse(Long haVnicInUse) {
      this.haVnicInUse = haVnicInUse;
   }

   public String getEdgeStatus() {
      return this.edgeStatus;
   }

   public void setEdgeStatus(String edgeStatus) {
      this.edgeStatus = edgeStatus;
   }

   public StructType _getType() {
      return StructDefinitions.edgeStatus;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("preRulesExists", BindingsUtil.toDataValue(this.preRulesExists, this._getType().getField("preRulesExists")));
      structValue.setField("featureStatuses", BindingsUtil.toDataValue(this.featureStatuses, this._getType().getField("featureStatuses")));
      structValue.setField("timestamp", BindingsUtil.toDataValue(this.timestamp, this._getType().getField("timestamp")));
      structValue.setField("publishStatus", BindingsUtil.toDataValue(this.publishStatus, this._getType().getField("publishStatus")));
      structValue.setField("lastPublishedPreRulesGenerationNumber", BindingsUtil.toDataValue(this.lastPublishedPreRulesGenerationNumber, this._getType().getField("lastPublishedPreRulesGenerationNumber")));
      structValue.setField("version", BindingsUtil.toDataValue(this.version, this._getType().getField("version")));
      structValue.setField("edgeVmStatus", BindingsUtil.toDataValue(this.edgeVmStatus, this._getType().getField("edgeVmStatus")));
      structValue.setField("activeVseHaIndex", BindingsUtil.toDataValue(this.activeVseHaIndex, this._getType().getField("activeVseHaIndex")));
      structValue.setField("systemStatus", BindingsUtil.toDataValue(this.systemStatus, this._getType().getField("systemStatus")));
      structValue.setField("haVnicInUse", BindingsUtil.toDataValue(this.haVnicInUse, this._getType().getField("haVnicInUse")));
      structValue.setField("edgeStatus", BindingsUtil.toDataValue(this.edgeStatus, this._getType().getField("edgeStatus")));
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
      return StructDefinitions.edgeStatus;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static EdgeStatus _newInstance(StructValue structValue) {
      return new EdgeStatus(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.edgeStatus.getName());
   }

   public static final class Builder {
      private Boolean preRulesExists;
      private List<FeatureStatus> featureStatuses;
      private Long timestamp;
      private String publishStatus;
      private Long lastPublishedPreRulesGenerationNumber;
      private Long version;
      private List<EdgeVmStatus> edgeVmStatus;
      private Long activeVseHaIndex;
      private String systemStatus;
      private Long haVnicInUse;
      private String edgeStatus;

      public EdgeStatus.Builder setPreRulesExists(Boolean preRulesExists) {
         this.preRulesExists = preRulesExists;
         return this;
      }

      public EdgeStatus.Builder setFeatureStatuses(List<FeatureStatus> featureStatuses) {
         this.featureStatuses = featureStatuses;
         return this;
      }

      public EdgeStatus.Builder setTimestamp(Long timestamp) {
         this.timestamp = timestamp;
         return this;
      }

      public EdgeStatus.Builder setPublishStatus(String publishStatus) {
         this.publishStatus = publishStatus;
         return this;
      }

      public EdgeStatus.Builder setLastPublishedPreRulesGenerationNumber(Long lastPublishedPreRulesGenerationNumber) {
         this.lastPublishedPreRulesGenerationNumber = lastPublishedPreRulesGenerationNumber;
         return this;
      }

      public EdgeStatus.Builder setVersion(Long version) {
         this.version = version;
         return this;
      }

      public EdgeStatus.Builder setEdgeVmStatus(List<EdgeVmStatus> edgeVmStatus) {
         this.edgeVmStatus = edgeVmStatus;
         return this;
      }

      public EdgeStatus.Builder setActiveVseHaIndex(Long activeVseHaIndex) {
         this.activeVseHaIndex = activeVseHaIndex;
         return this;
      }

      public EdgeStatus.Builder setSystemStatus(String systemStatus) {
         this.systemStatus = systemStatus;
         return this;
      }

      public EdgeStatus.Builder setHaVnicInUse(Long haVnicInUse) {
         this.haVnicInUse = haVnicInUse;
         return this;
      }

      public EdgeStatus.Builder setEdgeStatus(String edgeStatus) {
         this.edgeStatus = edgeStatus;
         return this;
      }

      public EdgeStatus build() {
         EdgeStatus result = new EdgeStatus();
         result.setPreRulesExists(this.preRulesExists);
         result.setFeatureStatuses(this.featureStatuses);
         result.setTimestamp(this.timestamp);
         result.setPublishStatus(this.publishStatus);
         result.setLastPublishedPreRulesGenerationNumber(this.lastPublishedPreRulesGenerationNumber);
         result.setVersion(this.version);
         result.setEdgeVmStatus(this.edgeVmStatus);
         result.setActiveVseHaIndex(this.activeVseHaIndex);
         result.setSystemStatus(this.systemStatus);
         result.setHaVnicInUse(this.haVnicInUse);
         result.setEdgeStatus(this.edgeStatus);
         return result;
      }
   }
}
