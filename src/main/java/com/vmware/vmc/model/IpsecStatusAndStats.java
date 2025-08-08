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

public final class IpsecStatusAndStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long timeStamp;
   private String serverStatus;
   private List<IpsecSiteStats> siteStatistics;
   protected final StructValue __dynamicStructureFields;

   public IpsecStatusAndStats() {
      this(createEmptyStructValue());
   }

   protected IpsecStatusAndStats(StructValue __dynamicStructureFields) {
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

   public List<IpsecSiteStats> getSiteStatistics() {
      return this.siteStatistics;
   }

   public void setSiteStatistics(List<IpsecSiteStats> siteStatistics) {
      this.siteStatistics = siteStatistics;
   }

   public StructType _getType() {
      return StructDefinitions.ipsecStatusAndStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("timeStamp", BindingsUtil.toDataValue(this.timeStamp, this._getType().getField("timeStamp")));
      structValue.setField("serverStatus", BindingsUtil.toDataValue(this.serverStatus, this._getType().getField("serverStatus")));
      structValue.setField("siteStatistics", BindingsUtil.toDataValue(this.siteStatistics, this._getType().getField("siteStatistics")));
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
      return StructDefinitions.ipsecStatusAndStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static IpsecStatusAndStats _newInstance(StructValue structValue) {
      return new IpsecStatusAndStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipsecStatusAndStats.getName());
   }

   public static final class Builder {
      private Long timeStamp;
      private String serverStatus;
      private List<IpsecSiteStats> siteStatistics;

      public IpsecStatusAndStats.Builder setTimeStamp(Long timeStamp) {
         this.timeStamp = timeStamp;
         return this;
      }

      public IpsecStatusAndStats.Builder setServerStatus(String serverStatus) {
         this.serverStatus = serverStatus;
         return this;
      }

      public IpsecStatusAndStats.Builder setSiteStatistics(List<IpsecSiteStats> siteStatistics) {
         this.siteStatistics = siteStatistics;
         return this;
      }

      public IpsecStatusAndStats build() {
         IpsecStatusAndStats result = new IpsecStatusAndStats();
         result.setTimeStamp(this.timeStamp);
         result.setServerStatus(this.serverStatus);
         result.setSiteStatistics(this.siteStatistics);
         return result;
      }
   }
}
