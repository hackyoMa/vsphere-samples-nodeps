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

public final class MapZonesRequest implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String connectedAccountId;
   private String orgId;
   private List<String> petronasRegionsToMap;
   protected final StructValue __dynamicStructureFields;

   public MapZonesRequest() {
      this(createEmptyStructValue());
   }

   protected MapZonesRequest(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getConnectedAccountId() {
      return this.connectedAccountId;
   }

   public void setConnectedAccountId(String connectedAccountId) {
      this.connectedAccountId = connectedAccountId;
   }

   public String getOrgId() {
      return this.orgId;
   }

   public void setOrgId(String orgId) {
      this.orgId = orgId;
   }

   public List<String> getPetronasRegionsToMap() {
      return this.petronasRegionsToMap;
   }

   public void setPetronasRegionsToMap(List<String> petronasRegionsToMap) {
      this.petronasRegionsToMap = petronasRegionsToMap;
   }

   public StructType _getType() {
      return StructDefinitions.mapZonesRequest;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("connected_account_id", BindingsUtil.toDataValue(this.connectedAccountId, this._getType().getField("connected_account_id")));
      structValue.setField("org_id", BindingsUtil.toDataValue(this.orgId, this._getType().getField("org_id")));
      structValue.setField("petronas_regions_to_map", BindingsUtil.toDataValue(this.petronasRegionsToMap, this._getType().getField("petronas_regions_to_map")));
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
      return StructDefinitions.mapZonesRequest;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static MapZonesRequest _newInstance(StructValue structValue) {
      return new MapZonesRequest(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.mapZonesRequest.getName());
   }

   public static final class Builder {
      private String connectedAccountId;
      private String orgId;
      private List<String> petronasRegionsToMap;

      public MapZonesRequest.Builder setConnectedAccountId(String connectedAccountId) {
         this.connectedAccountId = connectedAccountId;
         return this;
      }

      public MapZonesRequest.Builder setOrgId(String orgId) {
         this.orgId = orgId;
         return this;
      }

      public MapZonesRequest.Builder setPetronasRegionsToMap(List<String> petronasRegionsToMap) {
         this.petronasRegionsToMap = petronasRegionsToMap;
         return this;
      }

      public MapZonesRequest build() {
         MapZonesRequest result = new MapZonesRequest();
         result.setConnectedAccountId(this.connectedAccountId);
         result.setOrgId(this.orgId);
         result.setPetronasRegionsToMap(this.petronasRegionsToMap);
         return result;
      }
   }
}
