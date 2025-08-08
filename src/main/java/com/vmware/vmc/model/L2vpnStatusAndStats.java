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

public final class L2vpnStatusAndStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long timeStamp;
   private String serverStatus;
   private List<L2vpnStats> siteStats;
   protected final StructValue __dynamicStructureFields;

   public L2vpnStatusAndStats() {
      this(createEmptyStructValue());
   }

   protected L2vpnStatusAndStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getTimeStamp() {
      return this.timeStamp;
   }

   public void setTimeStamp(Long timeStamp) {
      this.timeStamp = timeStamp;
   }

   public String getServerStatus() {
      return this.serverStatus;
   }

   public void setServerStatus(String serverStatus) {
      this.serverStatus = serverStatus;
   }

   public List<L2vpnStats> getSiteStats() {
      return this.siteStats;
   }

   public void setSiteStats(List<L2vpnStats> siteStats) {
      this.siteStats = siteStats;
   }

   public StructType _getType() {
      return StructDefinitions.l2vpnStatusAndStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("timeStamp", BindingsUtil.toDataValue(this.timeStamp, this._getType().getField("timeStamp")));
      structValue.setField("serverStatus", BindingsUtil.toDataValue(this.serverStatus, this._getType().getField("serverStatus")));
      structValue.setField("siteStats", BindingsUtil.toDataValue(this.siteStats, this._getType().getField("siteStats")));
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
      return StructDefinitions.l2vpnStatusAndStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static L2vpnStatusAndStats _newInstance(StructValue structValue) {
      return new L2vpnStatusAndStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.l2vpnStatusAndStats.getName());
   }

   public static final class Builder {
      private Long timeStamp;
      private String serverStatus;
      private List<L2vpnStats> siteStats;

      public L2vpnStatusAndStats.Builder setTimeStamp(Long timeStamp) {
         this.timeStamp = timeStamp;
         return this;
      }

      public L2vpnStatusAndStats.Builder setServerStatus(String serverStatus) {
         this.serverStatus = serverStatus;
         return this;
      }

      public L2vpnStatusAndStats.Builder setSiteStats(List<L2vpnStats> siteStats) {
         this.siteStats = siteStats;
         return this;
      }

      public L2vpnStatusAndStats build() {
         L2vpnStatusAndStats result = new L2vpnStatusAndStats();
         result.setTimeStamp(this.timeStamp);
         result.setServerStatus(this.serverStatus);
         result.setSiteStats(this.siteStats);
         return result;
      }
   }
}
