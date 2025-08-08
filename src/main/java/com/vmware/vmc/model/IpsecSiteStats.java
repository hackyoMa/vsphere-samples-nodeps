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

public final class IpsecSiteStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Long rxBytesOnSite;
   private List<IpsecTunnelStats> tunnelStats;
   private IpsecSiteIKEStatus ikeStatus;
   private String siteStatus;
   private Long txBytesFromSite;
   protected final StructValue __dynamicStructureFields;

   public IpsecSiteStats() {
      this(createEmptyStructValue());
   }

   protected IpsecSiteStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Long getRxBytesOnSite() {
      return this.rxBytesOnSite;
   }

   public void setRxBytesOnSite(Long rxBytesOnSite) {
      this.rxBytesOnSite = rxBytesOnSite;
   }

   public List<IpsecTunnelStats> getTunnelStats() {
      return this.tunnelStats;
   }

   public void setTunnelStats(List<IpsecTunnelStats> tunnelStats) {
      this.tunnelStats = tunnelStats;
   }

   public IpsecSiteIKEStatus getIkeStatus() {
      return this.ikeStatus;
   }

   public void setIkeStatus(IpsecSiteIKEStatus ikeStatus) {
      this.ikeStatus = ikeStatus;
   }

   public String getSiteStatus() {
      return this.siteStatus;
   }

   public void setSiteStatus(String siteStatus) {
      this.siteStatus = siteStatus;
   }

   public Long getTxBytesFromSite() {
      return this.txBytesFromSite;
   }

   public void setTxBytesFromSite(Long txBytesFromSite) {
      this.txBytesFromSite = txBytesFromSite;
   }

   public StructType _getType() {
      return StructDefinitions.ipsecSiteStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("rxBytesOnSite", BindingsUtil.toDataValue(this.rxBytesOnSite, this._getType().getField("rxBytesOnSite")));
      structValue.setField("tunnelStats", BindingsUtil.toDataValue(this.tunnelStats, this._getType().getField("tunnelStats")));
      structValue.setField("ikeStatus", BindingsUtil.toDataValue(this.ikeStatus, this._getType().getField("ikeStatus")));
      structValue.setField("siteStatus", BindingsUtil.toDataValue(this.siteStatus, this._getType().getField("siteStatus")));
      structValue.setField("txBytesFromSite", BindingsUtil.toDataValue(this.txBytesFromSite, this._getType().getField("txBytesFromSite")));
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
      return StructDefinitions.ipsecSiteStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static IpsecSiteStats _newInstance(StructValue structValue) {
      return new IpsecSiteStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipsecSiteStats.getName());
   }

   public static final class Builder {
      private Long rxBytesOnSite;
      private List<IpsecTunnelStats> tunnelStats;
      private IpsecSiteIKEStatus ikeStatus;
      private String siteStatus;
      private Long txBytesFromSite;

      public IpsecSiteStats.Builder setRxBytesOnSite(Long rxBytesOnSite) {
         this.rxBytesOnSite = rxBytesOnSite;
         return this;
      }

      public IpsecSiteStats.Builder setTunnelStats(List<IpsecTunnelStats> tunnelStats) {
         this.tunnelStats = tunnelStats;
         return this;
      }

      public IpsecSiteStats.Builder setIkeStatus(IpsecSiteIKEStatus ikeStatus) {
         this.ikeStatus = ikeStatus;
         return this;
      }

      public IpsecSiteStats.Builder setSiteStatus(String siteStatus) {
         this.siteStatus = siteStatus;
         return this;
      }

      public IpsecSiteStats.Builder setTxBytesFromSite(Long txBytesFromSite) {
         this.txBytesFromSite = txBytesFromSite;
         return this;
      }

      public IpsecSiteStats build() {
         IpsecSiteStats result = new IpsecSiteStats();
         result.setRxBytesOnSite(this.rxBytesOnSite);
         result.setTunnelStats(this.tunnelStats);
         result.setIkeStatus(this.ikeStatus);
         result.setSiteStatus(this.siteStatus);
         result.setTxBytesFromSite(this.txBytesFromSite);
         return result;
      }
   }
}
