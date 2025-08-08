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

public final class IpsecTunnelStats implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String tunnelStatus;
   private String peerSPI;
   private Long rxBytesOnLocalSubnet;
   private String establishedDate;
   private String peerSubnet;
   private String authenticationAlgorithm;
   private String tunnelState;
   private Long txBytesFromLocalSubnet;
   private String lastInformationalMessage;
   private String localSPI;
   private String encryptionAlgorithm;
   private String localSubnet;
   protected final StructValue __dynamicStructureFields;

   public IpsecTunnelStats() {
      this(createEmptyStructValue());
   }

   protected IpsecTunnelStats(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getTunnelStatus() {
      return this.tunnelStatus;
   }

   public void setTunnelStatus(String tunnelStatus) {
      this.tunnelStatus = tunnelStatus;
   }

   public String getPeerSPI() {
      return this.peerSPI;
   }

   public void setPeerSPI(String peerSPI) {
      this.peerSPI = peerSPI;
   }

   public Long getRxBytesOnLocalSubnet() {
      return this.rxBytesOnLocalSubnet;
   }

   public void setRxBytesOnLocalSubnet(Long rxBytesOnLocalSubnet) {
      this.rxBytesOnLocalSubnet = rxBytesOnLocalSubnet;
   }

   public String getEstablishedDate() {
      return this.establishedDate;
   }

   public void setEstablishedDate(String establishedDate) {
      this.establishedDate = establishedDate;
   }

   public String getPeerSubnet() {
      return this.peerSubnet;
   }

   public void setPeerSubnet(String peerSubnet) {
      this.peerSubnet = peerSubnet;
   }

   public String getAuthenticationAlgorithm() {
      return this.authenticationAlgorithm;
   }

   public void setAuthenticationAlgorithm(String authenticationAlgorithm) {
      this.authenticationAlgorithm = authenticationAlgorithm;
   }

   public String getTunnelState() {
      return this.tunnelState;
   }

   public void setTunnelState(String tunnelState) {
      this.tunnelState = tunnelState;
   }

   public Long getTxBytesFromLocalSubnet() {
      return this.txBytesFromLocalSubnet;
   }

   public void setTxBytesFromLocalSubnet(Long txBytesFromLocalSubnet) {
      this.txBytesFromLocalSubnet = txBytesFromLocalSubnet;
   }

   public String getLastInformationalMessage() {
      return this.lastInformationalMessage;
   }

   public void setLastInformationalMessage(String lastInformationalMessage) {
      this.lastInformationalMessage = lastInformationalMessage;
   }

   public String getLocalSPI() {
      return this.localSPI;
   }

   public void setLocalSPI(String localSPI) {
      this.localSPI = localSPI;
   }

   public String getEncryptionAlgorithm() {
      return this.encryptionAlgorithm;
   }

   public void setEncryptionAlgorithm(String encryptionAlgorithm) {
      this.encryptionAlgorithm = encryptionAlgorithm;
   }

   public String getLocalSubnet() {
      return this.localSubnet;
   }

   public void setLocalSubnet(String localSubnet) {
      this.localSubnet = localSubnet;
   }

   public StructType _getType() {
      return StructDefinitions.ipsecTunnelStats;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("tunnelStatus", BindingsUtil.toDataValue(this.tunnelStatus, this._getType().getField("tunnelStatus")));
      structValue.setField("peerSPI", BindingsUtil.toDataValue(this.peerSPI, this._getType().getField("peerSPI")));
      structValue.setField("rxBytesOnLocalSubnet", BindingsUtil.toDataValue(this.rxBytesOnLocalSubnet, this._getType().getField("rxBytesOnLocalSubnet")));
      structValue.setField("establishedDate", BindingsUtil.toDataValue(this.establishedDate, this._getType().getField("establishedDate")));
      structValue.setField("peerSubnet", BindingsUtil.toDataValue(this.peerSubnet, this._getType().getField("peerSubnet")));
      structValue.setField("authenticationAlgorithm", BindingsUtil.toDataValue(this.authenticationAlgorithm, this._getType().getField("authenticationAlgorithm")));
      structValue.setField("tunnelState", BindingsUtil.toDataValue(this.tunnelState, this._getType().getField("tunnelState")));
      structValue.setField("txBytesFromLocalSubnet", BindingsUtil.toDataValue(this.txBytesFromLocalSubnet, this._getType().getField("txBytesFromLocalSubnet")));
      structValue.setField("lastInformationalMessage", BindingsUtil.toDataValue(this.lastInformationalMessage, this._getType().getField("lastInformationalMessage")));
      structValue.setField("localSPI", BindingsUtil.toDataValue(this.localSPI, this._getType().getField("localSPI")));
      structValue.setField("encryptionAlgorithm", BindingsUtil.toDataValue(this.encryptionAlgorithm, this._getType().getField("encryptionAlgorithm")));
      structValue.setField("localSubnet", BindingsUtil.toDataValue(this.localSubnet, this._getType().getField("localSubnet")));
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
      return StructDefinitions.ipsecTunnelStats;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static IpsecTunnelStats _newInstance(StructValue structValue) {
      return new IpsecTunnelStats(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipsecTunnelStats.getName());
   }

   public static final class Builder {
      private String tunnelStatus;
      private String peerSPI;
      private Long rxBytesOnLocalSubnet;
      private String establishedDate;
      private String peerSubnet;
      private String authenticationAlgorithm;
      private String tunnelState;
      private Long txBytesFromLocalSubnet;
      private String lastInformationalMessage;
      private String localSPI;
      private String encryptionAlgorithm;
      private String localSubnet;

      public IpsecTunnelStats.Builder setTunnelStatus(String tunnelStatus) {
         this.tunnelStatus = tunnelStatus;
         return this;
      }

      public IpsecTunnelStats.Builder setPeerSPI(String peerSPI) {
         this.peerSPI = peerSPI;
         return this;
      }

      public IpsecTunnelStats.Builder setRxBytesOnLocalSubnet(Long rxBytesOnLocalSubnet) {
         this.rxBytesOnLocalSubnet = rxBytesOnLocalSubnet;
         return this;
      }

      public IpsecTunnelStats.Builder setEstablishedDate(String establishedDate) {
         this.establishedDate = establishedDate;
         return this;
      }

      public IpsecTunnelStats.Builder setPeerSubnet(String peerSubnet) {
         this.peerSubnet = peerSubnet;
         return this;
      }

      public IpsecTunnelStats.Builder setAuthenticationAlgorithm(String authenticationAlgorithm) {
         this.authenticationAlgorithm = authenticationAlgorithm;
         return this;
      }

      public IpsecTunnelStats.Builder setTunnelState(String tunnelState) {
         this.tunnelState = tunnelState;
         return this;
      }

      public IpsecTunnelStats.Builder setTxBytesFromLocalSubnet(Long txBytesFromLocalSubnet) {
         this.txBytesFromLocalSubnet = txBytesFromLocalSubnet;
         return this;
      }

      public IpsecTunnelStats.Builder setLastInformationalMessage(String lastInformationalMessage) {
         this.lastInformationalMessage = lastInformationalMessage;
         return this;
      }

      public IpsecTunnelStats.Builder setLocalSPI(String localSPI) {
         this.localSPI = localSPI;
         return this;
      }

      public IpsecTunnelStats.Builder setEncryptionAlgorithm(String encryptionAlgorithm) {
         this.encryptionAlgorithm = encryptionAlgorithm;
         return this;
      }

      public IpsecTunnelStats.Builder setLocalSubnet(String localSubnet) {
         this.localSubnet = localSubnet;
         return this;
      }

      public IpsecTunnelStats build() {
         IpsecTunnelStats result = new IpsecTunnelStats();
         result.setTunnelStatus(this.tunnelStatus);
         result.setPeerSPI(this.peerSPI);
         result.setRxBytesOnLocalSubnet(this.rxBytesOnLocalSubnet);
         result.setEstablishedDate(this.establishedDate);
         result.setPeerSubnet(this.peerSubnet);
         result.setAuthenticationAlgorithm(this.authenticationAlgorithm);
         result.setTunnelState(this.tunnelState);
         result.setTxBytesFromLocalSubnet(this.txBytesFromLocalSubnet);
         result.setLastInformationalMessage(this.lastInformationalMessage);
         result.setLocalSPI(this.localSPI);
         result.setEncryptionAlgorithm(this.encryptionAlgorithm);
         result.setLocalSubnet(this.localSubnet);
         return result;
      }
   }
}
