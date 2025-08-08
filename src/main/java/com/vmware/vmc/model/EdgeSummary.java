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

public final class EdgeSummary implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private FeatureCapabilities featureCapabilities;
   private String edgeType;
   private LogicalRouterScopes logicalRouterScopes;
   private EdgeJob recentJobInfo;
   private Boolean hypervisorAssist;
   private Long edgeAssistId;
   private String edgeStatus;
   private String edgeAssistInstanceName;
   private String objectId;
   private String nodeId;
   private String id;
   private String datacenterName;
   private String state;
   private String clientHandle;
   private ScopeInfo scope;
   private ObjectType type;
   private Long revision;
   private String vsmUuid;
   private String description;
   private List<ExtendedAttribute> extendedAttributes;
   private Boolean localEgressEnabled;
   private Long universalRevision;
   private List<String> allowedActions;
   private String objectTypeName;
   private Boolean isUpgradeAvailable;
   private Boolean isUniversal;
   private String name;
   private String lrouterUuid;
   private AppliancesSummary appliancesSummary;
   private String apiVersion;
   private String tenantId;
   private String datacenterMoid;
   private Long numberOfConnectedVnics;
   protected final StructValue __dynamicStructureFields;

   public EdgeSummary() {
      this(createEmptyStructValue());
   }

   protected EdgeSummary(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public FeatureCapabilities getFeatureCapabilities() {
      return this.featureCapabilities;
   }

   public void setFeatureCapabilities(FeatureCapabilities featureCapabilities) {
      this.featureCapabilities = featureCapabilities;
   }

   public String getEdgeType() {
      return this.edgeType;
   }

   public void setEdgeType(String edgeType) {
      this.edgeType = edgeType;
   }

   public LogicalRouterScopes getLogicalRouterScopes() {
      return this.logicalRouterScopes;
   }

   public void setLogicalRouterScopes(LogicalRouterScopes logicalRouterScopes) {
      this.logicalRouterScopes = logicalRouterScopes;
   }

   public EdgeJob getRecentJobInfo() {
      return this.recentJobInfo;
   }

   public void setRecentJobInfo(EdgeJob recentJobInfo) {
      this.recentJobInfo = recentJobInfo;
   }

   public Boolean getHypervisorAssist() {
      return this.hypervisorAssist;
   }

   public void setHypervisorAssist(Boolean hypervisorAssist) {
      this.hypervisorAssist = hypervisorAssist;
   }

   public Long getEdgeAssistId() {
      return this.edgeAssistId;
   }

   public void setEdgeAssistId(Long edgeAssistId) {
      this.edgeAssistId = edgeAssistId;
   }

   public String getEdgeStatus() {
      return this.edgeStatus;
   }

   public void setEdgeStatus(String edgeStatus) {
      this.edgeStatus = edgeStatus;
   }

   public String getEdgeAssistInstanceName() {
      return this.edgeAssistInstanceName;
   }

   public void setEdgeAssistInstanceName(String edgeAssistInstanceName) {
      this.edgeAssistInstanceName = edgeAssistInstanceName;
   }

   public String getObjectId() {
      return this.objectId;
   }

   public void setObjectId(String objectId) {
      this.objectId = objectId;
   }

   public String getNodeId() {
      return this.nodeId;
   }

   public void setNodeId(String nodeId) {
      this.nodeId = nodeId;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public String getDatacenterName() {
      return this.datacenterName;
   }

   public void setDatacenterName(String datacenterName) {
      this.datacenterName = datacenterName;
   }

   public String getState() {
      return this.state;
   }

   public void setState(String state) {
      this.state = state;
   }

   public String getClientHandle() {
      return this.clientHandle;
   }

   public void setClientHandle(String clientHandle) {
      this.clientHandle = clientHandle;
   }

   public ScopeInfo getScope() {
      return this.scope;
   }

   public void setScope(ScopeInfo scope) {
      this.scope = scope;
   }

   public ObjectType getType() {
      return this.type;
   }

   public void setType(ObjectType type) {
      this.type = type;
   }

   public Long getRevision() {
      return this.revision;
   }

   public void setRevision(Long revision) {
      this.revision = revision;
   }

   public String getVsmUuid() {
      return this.vsmUuid;
   }

   public void setVsmUuid(String vsmUuid) {
      this.vsmUuid = vsmUuid;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public List<ExtendedAttribute> getExtendedAttributes() {
      return this.extendedAttributes;
   }

   public void setExtendedAttributes(List<ExtendedAttribute> extendedAttributes) {
      this.extendedAttributes = extendedAttributes;
   }

   public Boolean getLocalEgressEnabled() {
      return this.localEgressEnabled;
   }

   public void setLocalEgressEnabled(Boolean localEgressEnabled) {
      this.localEgressEnabled = localEgressEnabled;
   }

   public Long getUniversalRevision() {
      return this.universalRevision;
   }

   public void setUniversalRevision(Long universalRevision) {
      this.universalRevision = universalRevision;
   }

   public List<String> getAllowedActions() {
      return this.allowedActions;
   }

   public void setAllowedActions(List<String> allowedActions) {
      this.allowedActions = allowedActions;
   }

   public String getObjectTypeName() {
      return this.objectTypeName;
   }

   public void setObjectTypeName(String objectTypeName) {
      this.objectTypeName = objectTypeName;
   }

   public Boolean getIsUpgradeAvailable() {
      return this.isUpgradeAvailable;
   }

   public void setIsUpgradeAvailable(Boolean isUpgradeAvailable) {
      this.isUpgradeAvailable = isUpgradeAvailable;
   }

   public Boolean getIsUniversal() {
      return this.isUniversal;
   }

   public void setIsUniversal(Boolean isUniversal) {
      this.isUniversal = isUniversal;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getLrouterUuid() {
      return this.lrouterUuid;
   }

   public void setLrouterUuid(String lrouterUuid) {
      this.lrouterUuid = lrouterUuid;
   }

   public AppliancesSummary getAppliancesSummary() {
      return this.appliancesSummary;
   }

   public void setAppliancesSummary(AppliancesSummary appliancesSummary) {
      this.appliancesSummary = appliancesSummary;
   }

   public String getApiVersion() {
      return this.apiVersion;
   }

   public void setApiVersion(String apiVersion) {
      this.apiVersion = apiVersion;
   }

   public String getTenantId() {
      return this.tenantId;
   }

   public void setTenantId(String tenantId) {
      this.tenantId = tenantId;
   }

   public String getDatacenterMoid() {
      return this.datacenterMoid;
   }

   public void setDatacenterMoid(String datacenterMoid) {
      this.datacenterMoid = datacenterMoid;
   }

   public Long getNumberOfConnectedVnics() {
      return this.numberOfConnectedVnics;
   }

   public void setNumberOfConnectedVnics(Long numberOfConnectedVnics) {
      this.numberOfConnectedVnics = numberOfConnectedVnics;
   }

   public StructType _getType() {
      return StructDefinitions.edgeSummary;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("featureCapabilities", BindingsUtil.toDataValue(this.featureCapabilities, this._getType().getField("featureCapabilities")));
      structValue.setField("edgeType", BindingsUtil.toDataValue(this.edgeType, this._getType().getField("edgeType")));
      structValue.setField("logicalRouterScopes", BindingsUtil.toDataValue(this.logicalRouterScopes, this._getType().getField("logicalRouterScopes")));
      structValue.setField("recentJobInfo", BindingsUtil.toDataValue(this.recentJobInfo, this._getType().getField("recentJobInfo")));
      structValue.setField("hypervisorAssist", BindingsUtil.toDataValue(this.hypervisorAssist, this._getType().getField("hypervisorAssist")));
      structValue.setField("edgeAssistId", BindingsUtil.toDataValue(this.edgeAssistId, this._getType().getField("edgeAssistId")));
      structValue.setField("edgeStatus", BindingsUtil.toDataValue(this.edgeStatus, this._getType().getField("edgeStatus")));
      structValue.setField("edgeAssistInstanceName", BindingsUtil.toDataValue(this.edgeAssistInstanceName, this._getType().getField("edgeAssistInstanceName")));
      structValue.setField("objectId", BindingsUtil.toDataValue(this.objectId, this._getType().getField("objectId")));
      structValue.setField("nodeId", BindingsUtil.toDataValue(this.nodeId, this._getType().getField("nodeId")));
      structValue.setField("id", BindingsUtil.toDataValue(this.id, this._getType().getField("id")));
      structValue.setField("datacenterName", BindingsUtil.toDataValue(this.datacenterName, this._getType().getField("datacenterName")));
      structValue.setField("state", BindingsUtil.toDataValue(this.state, this._getType().getField("state")));
      structValue.setField("clientHandle", BindingsUtil.toDataValue(this.clientHandle, this._getType().getField("clientHandle")));
      structValue.setField("scope", BindingsUtil.toDataValue(this.scope, this._getType().getField("scope")));
      structValue.setField("type", BindingsUtil.toDataValue(this.type, this._getType().getField("type")));
      structValue.setField("revision", BindingsUtil.toDataValue(this.revision, this._getType().getField("revision")));
      structValue.setField("vsmUuid", BindingsUtil.toDataValue(this.vsmUuid, this._getType().getField("vsmUuid")));
      structValue.setField("description", BindingsUtil.toDataValue(this.description, this._getType().getField("description")));
      structValue.setField("extendedAttributes", BindingsUtil.toDataValue(this.extendedAttributes, this._getType().getField("extendedAttributes")));
      structValue.setField("localEgressEnabled", BindingsUtil.toDataValue(this.localEgressEnabled, this._getType().getField("localEgressEnabled")));
      structValue.setField("universalRevision", BindingsUtil.toDataValue(this.universalRevision, this._getType().getField("universalRevision")));
      structValue.setField("allowedActions", BindingsUtil.toDataValue(this.allowedActions, this._getType().getField("allowedActions")));
      structValue.setField("objectTypeName", BindingsUtil.toDataValue(this.objectTypeName, this._getType().getField("objectTypeName")));
      structValue.setField("isUpgradeAvailable", BindingsUtil.toDataValue(this.isUpgradeAvailable, this._getType().getField("isUpgradeAvailable")));
      structValue.setField("isUniversal", BindingsUtil.toDataValue(this.isUniversal, this._getType().getField("isUniversal")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("lrouterUuid", BindingsUtil.toDataValue(this.lrouterUuid, this._getType().getField("lrouterUuid")));
      structValue.setField("appliancesSummary", BindingsUtil.toDataValue(this.appliancesSummary, this._getType().getField("appliancesSummary")));
      structValue.setField("apiVersion", BindingsUtil.toDataValue(this.apiVersion, this._getType().getField("apiVersion")));
      structValue.setField("tenantId", BindingsUtil.toDataValue(this.tenantId, this._getType().getField("tenantId")));
      structValue.setField("datacenterMoid", BindingsUtil.toDataValue(this.datacenterMoid, this._getType().getField("datacenterMoid")));
      structValue.setField("numberOfConnectedVnics", BindingsUtil.toDataValue(this.numberOfConnectedVnics, this._getType().getField("numberOfConnectedVnics")));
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
      return StructDefinitions.edgeSummary;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static EdgeSummary _newInstance(StructValue structValue) {
      return new EdgeSummary(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.edgeSummary.getName());
   }

   public static final class Builder {
      private FeatureCapabilities featureCapabilities;
      private String edgeType;
      private LogicalRouterScopes logicalRouterScopes;
      private EdgeJob recentJobInfo;
      private Boolean hypervisorAssist;
      private Long edgeAssistId;
      private String edgeStatus;
      private String edgeAssistInstanceName;
      private String objectId;
      private String nodeId;
      private String id;
      private String datacenterName;
      private String state;
      private String clientHandle;
      private ScopeInfo scope;
      private ObjectType type;
      private Long revision;
      private String vsmUuid;
      private String description;
      private List<ExtendedAttribute> extendedAttributes;
      private Boolean localEgressEnabled;
      private Long universalRevision;
      private List<String> allowedActions;
      private String objectTypeName;
      private Boolean isUpgradeAvailable;
      private Boolean isUniversal;
      private String name;
      private String lrouterUuid;
      private AppliancesSummary appliancesSummary;
      private String apiVersion;
      private String tenantId;
      private String datacenterMoid;
      private Long numberOfConnectedVnics;

      public EdgeSummary.Builder setFeatureCapabilities(FeatureCapabilities featureCapabilities) {
         this.featureCapabilities = featureCapabilities;
         return this;
      }

      public EdgeSummary.Builder setEdgeType(String edgeType) {
         this.edgeType = edgeType;
         return this;
      }

      public EdgeSummary.Builder setLogicalRouterScopes(LogicalRouterScopes logicalRouterScopes) {
         this.logicalRouterScopes = logicalRouterScopes;
         return this;
      }

      public EdgeSummary.Builder setRecentJobInfo(EdgeJob recentJobInfo) {
         this.recentJobInfo = recentJobInfo;
         return this;
      }

      public EdgeSummary.Builder setHypervisorAssist(Boolean hypervisorAssist) {
         this.hypervisorAssist = hypervisorAssist;
         return this;
      }

      public EdgeSummary.Builder setEdgeAssistId(Long edgeAssistId) {
         this.edgeAssistId = edgeAssistId;
         return this;
      }

      public EdgeSummary.Builder setEdgeStatus(String edgeStatus) {
         this.edgeStatus = edgeStatus;
         return this;
      }

      public EdgeSummary.Builder setEdgeAssistInstanceName(String edgeAssistInstanceName) {
         this.edgeAssistInstanceName = edgeAssistInstanceName;
         return this;
      }

      public EdgeSummary.Builder setObjectId(String objectId) {
         this.objectId = objectId;
         return this;
      }

      public EdgeSummary.Builder setNodeId(String nodeId) {
         this.nodeId = nodeId;
         return this;
      }

      public EdgeSummary.Builder setId(String id) {
         this.id = id;
         return this;
      }

      public EdgeSummary.Builder setDatacenterName(String datacenterName) {
         this.datacenterName = datacenterName;
         return this;
      }

      public EdgeSummary.Builder setState(String state) {
         this.state = state;
         return this;
      }

      public EdgeSummary.Builder setClientHandle(String clientHandle) {
         this.clientHandle = clientHandle;
         return this;
      }

      public EdgeSummary.Builder setScope(ScopeInfo scope) {
         this.scope = scope;
         return this;
      }

      public EdgeSummary.Builder setType(ObjectType type) {
         this.type = type;
         return this;
      }

      public EdgeSummary.Builder setRevision(Long revision) {
         this.revision = revision;
         return this;
      }

      public EdgeSummary.Builder setVsmUuid(String vsmUuid) {
         this.vsmUuid = vsmUuid;
         return this;
      }

      public EdgeSummary.Builder setDescription(String description) {
         this.description = description;
         return this;
      }

      public EdgeSummary.Builder setExtendedAttributes(List<ExtendedAttribute> extendedAttributes) {
         this.extendedAttributes = extendedAttributes;
         return this;
      }

      public EdgeSummary.Builder setLocalEgressEnabled(Boolean localEgressEnabled) {
         this.localEgressEnabled = localEgressEnabled;
         return this;
      }

      public EdgeSummary.Builder setUniversalRevision(Long universalRevision) {
         this.universalRevision = universalRevision;
         return this;
      }

      public EdgeSummary.Builder setAllowedActions(List<String> allowedActions) {
         this.allowedActions = allowedActions;
         return this;
      }

      public EdgeSummary.Builder setObjectTypeName(String objectTypeName) {
         this.objectTypeName = objectTypeName;
         return this;
      }

      public EdgeSummary.Builder setIsUpgradeAvailable(Boolean isUpgradeAvailable) {
         this.isUpgradeAvailable = isUpgradeAvailable;
         return this;
      }

      public EdgeSummary.Builder setIsUniversal(Boolean isUniversal) {
         this.isUniversal = isUniversal;
         return this;
      }

      public EdgeSummary.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public EdgeSummary.Builder setLrouterUuid(String lrouterUuid) {
         this.lrouterUuid = lrouterUuid;
         return this;
      }

      public EdgeSummary.Builder setAppliancesSummary(AppliancesSummary appliancesSummary) {
         this.appliancesSummary = appliancesSummary;
         return this;
      }

      public EdgeSummary.Builder setApiVersion(String apiVersion) {
         this.apiVersion = apiVersion;
         return this;
      }

      public EdgeSummary.Builder setTenantId(String tenantId) {
         this.tenantId = tenantId;
         return this;
      }

      public EdgeSummary.Builder setDatacenterMoid(String datacenterMoid) {
         this.datacenterMoid = datacenterMoid;
         return this;
      }

      public EdgeSummary.Builder setNumberOfConnectedVnics(Long numberOfConnectedVnics) {
         this.numberOfConnectedVnics = numberOfConnectedVnics;
         return this;
      }

      public EdgeSummary build() {
         EdgeSummary result = new EdgeSummary();
         result.setFeatureCapabilities(this.featureCapabilities);
         result.setEdgeType(this.edgeType);
         result.setLogicalRouterScopes(this.logicalRouterScopes);
         result.setRecentJobInfo(this.recentJobInfo);
         result.setHypervisorAssist(this.hypervisorAssist);
         result.setEdgeAssistId(this.edgeAssistId);
         result.setEdgeStatus(this.edgeStatus);
         result.setEdgeAssistInstanceName(this.edgeAssistInstanceName);
         result.setObjectId(this.objectId);
         result.setNodeId(this.nodeId);
         result.setId(this.id);
         result.setDatacenterName(this.datacenterName);
         result.setState(this.state);
         result.setClientHandle(this.clientHandle);
         result.setScope(this.scope);
         result.setType(this.type);
         result.setRevision(this.revision);
         result.setVsmUuid(this.vsmUuid);
         result.setDescription(this.description);
         result.setExtendedAttributes(this.extendedAttributes);
         result.setLocalEgressEnabled(this.localEgressEnabled);
         result.setUniversalRevision(this.universalRevision);
         result.setAllowedActions(this.allowedActions);
         result.setObjectTypeName(this.objectTypeName);
         result.setIsUpgradeAvailable(this.isUpgradeAvailable);
         result.setIsUniversal(this.isUniversal);
         result.setName(this.name);
         result.setLrouterUuid(this.lrouterUuid);
         result.setAppliancesSummary(this.appliancesSummary);
         result.setApiVersion(this.apiVersion);
         result.setTenantId(this.tenantId);
         result.setDatacenterMoid(this.datacenterMoid);
         result.setNumberOfConnectedVnics(this.numberOfConnectedVnics);
         return result;
      }
   }
}
