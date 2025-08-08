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

public final class L2vpnStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String tunnelStatus;
   private Long establishedDate;
   private String name;
   private Long droppedRxPackets;
   private String encryptionAlgorithm;
   private String failureMessage;
   private Long txBytesFromLocalSubnet;
   private Long rxBytesOnLocalSubnet;
   private Long droppedTxPackets;
   private Long lastUpdatedTime;
   protected final StructValue __dynamicStructureFields;

   public L2vpnStats() {
      this(createEmptyStructValue());
   }

   protected L2vpnStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getTunnelStatus() {
      return this.tunnelStatus;
   }

   public void setTunnelStatus(String tunnelStatus) {
      this.tunnelStatus = tunnelStatus;
   }

   public Long getEstablishedDate() {
      return this.establishedDate;
   }

   public void setEstablishedDate(Long establishedDate) {
      this.establishedDate = establishedDate;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Long getDroppedRxPackets() {
      return this.droppedRxPackets;
   }

   public void setDroppedRxPackets(Long droppedRxPackets) {
      this.droppedRxPackets = droppedRxPackets;
   }

   public String getEncryptionAlgorithm() {
      return this.encryptionAlgorithm;
   }

   public void setEncryptionAlgorithm(String encryptionAlgorithm) {
      this.encryptionAlgorithm = encryptionAlgorithm;
   }

   public String getFailureMessage() {
      return this.failureMessage;
   }

   public void setFailureMessage(String failureMessage) {
      this.failureMessage = failureMessage;
   }

   public Long getTxBytesFromLocalSubnet() {
      return this.txBytesFromLocalSubnet;
   }

   public void setTxBytesFromLocalSubnet(Long txBytesFromLocalSubnet) {
      this.txBytesFromLocalSubnet = txBytesFromLocalSubnet;
   }

   public Long getRxBytesOnLocalSubnet() {
      return this.rxBytesOnLocalSubnet;
   }

   public void setRxBytesOnLocalSubnet(Long rxBytesOnLocalSubnet) {
      this.rxBytesOnLocalSubnet = rxBytesOnLocalSubnet;
   }

   public Long getDroppedTxPackets() {
      return this.droppedTxPackets;
   }

   public void setDroppedTxPackets(Long droppedTxPackets) {
      this.droppedTxPackets = droppedTxPackets;
   }

   public Long getLastUpdatedTime() {
      return this.lastUpdatedTime;
   }

   public void setLastUpdatedTime(Long lastUpdatedTime) {
      this.lastUpdatedTime = lastUpdatedTime;
   }

   public StructType _getType() {
      return StructDefinitions.l2vpnStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("tunnelStatus", BindingsUtil.toDataValue(this.tunnelStatus, this._getType().getField("tunnelStatus")));
      structValue.setField("establishedDate", BindingsUtil.toDataValue(this.establishedDate, this._getType().getField("establishedDate")));
      structValue.setField("name", BindingsUtil.toDataValue(this.name, this._getType().getField("name")));
      structValue.setField("droppedRxPackets", BindingsUtil.toDataValue(this.droppedRxPackets, this._getType().getField("droppedRxPackets")));
      structValue.setField("encryptionAlgorithm", BindingsUtil.toDataValue(this.encryptionAlgorithm, this._getType().getField("encryptionAlgorithm")));
      structValue.setField("failureMessage", BindingsUtil.toDataValue(this.failureMessage, this._getType().getField("failureMessage")));
      structValue.setField("txBytesFromLocalSubnet", BindingsUtil.toDataValue(this.txBytesFromLocalSubnet, this._getType().getField("txBytesFromLocalSubnet")));
      structValue.setField("rxBytesOnLocalSubnet", BindingsUtil.toDataValue(this.rxBytesOnLocalSubnet, this._getType().getField("rxBytesOnLocalSubnet")));
      structValue.setField("droppedTxPackets", BindingsUtil.toDataValue(this.droppedTxPackets, this._getType().getField("droppedTxPackets")));
      structValue.setField("lastUpdatedTime", BindingsUtil.toDataValue(this.lastUpdatedTime, this._getType().getField("lastUpdatedTime")));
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
      return StructDefinitions.l2vpnStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static L2vpnStats _newInstance(StructValue structValue) {
      return new L2vpnStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.l2vpnStats.getName());
   }

   public static final class Builder {
      private String tunnelStatus;
      private Long establishedDate;
      private String name;
      private Long droppedRxPackets;
      private String encryptionAlgorithm;
      private String failureMessage;
      private Long txBytesFromLocalSubnet;
      private Long rxBytesOnLocalSubnet;
      private Long droppedTxPackets;
      private Long lastUpdatedTime;

      public L2vpnStats.Builder setTunnelStatus(String tunnelStatus) {
         this.tunnelStatus = tunnelStatus;
         return this;
      }

      public L2vpnStats.Builder setEstablishedDate(Long establishedDate) {
         this.establishedDate = establishedDate;
         return this;
      }

      public L2vpnStats.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public L2vpnStats.Builder setDroppedRxPackets(Long droppedRxPackets) {
         this.droppedRxPackets = droppedRxPackets;
         return this;
      }

      public L2vpnStats.Builder setEncryptionAlgorithm(String encryptionAlgorithm) {
         this.encryptionAlgorithm = encryptionAlgorithm;
         return this;
      }

      public L2vpnStats.Builder setFailureMessage(String failureMessage) {
         this.failureMessage = failureMessage;
         return this;
      }

      public L2vpnStats.Builder setTxBytesFromLocalSubnet(Long txBytesFromLocalSubnet) {
         this.txBytesFromLocalSubnet = txBytesFromLocalSubnet;
         return this;
      }

      public L2vpnStats.Builder setRxBytesOnLocalSubnet(Long rxBytesOnLocalSubnet) {
         this.rxBytesOnLocalSubnet = rxBytesOnLocalSubnet;
         return this;
      }

      public L2vpnStats.Builder setDroppedTxPackets(Long droppedTxPackets) {
         this.droppedTxPackets = droppedTxPackets;
         return this;
      }

      public L2vpnStats.Builder setLastUpdatedTime(Long lastUpdatedTime) {
         this.lastUpdatedTime = lastUpdatedTime;
         return this;
      }

      public L2vpnStats build() {
         L2vpnStats result = new L2vpnStats();
         result.setTunnelStatus(this.tunnelStatus);
         result.setEstablishedDate(this.establishedDate);
         result.setName(this.name);
         result.setDroppedRxPackets(this.droppedRxPackets);
         result.setEncryptionAlgorithm(this.encryptionAlgorithm);
         result.setFailureMessage(this.failureMessage);
         result.setTxBytesFromLocalSubnet(this.txBytesFromLocalSubnet);
         result.setRxBytesOnLocalSubnet(this.rxBytesOnLocalSubnet);
         result.setDroppedTxPackets(this.droppedTxPackets);
         result.setLastUpdatedTime(this.lastUpdatedTime);
         return result;
      }
   }
}
