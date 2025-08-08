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

public final class IpsecSiteIKEStatus implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private String channelStatus;
   private String channelState;
   private String peerIpAddress;
   private String localIpAddress;
   private List<String> peerSubnets;
   private String peerId;
   private String lastInformationalMessage;
   private List<String> localSubnets;
   protected final StructValue __dynamicStructureFields;

   public IpsecSiteIKEStatus() {
      this(createEmptyStructValue());
   }

   protected IpsecSiteIKEStatus(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public String getChannelStatus() {
      return this.channelStatus;
   }

   public void setChannelStatus(String channelStatus) {
      this.channelStatus = channelStatus;
   }

   public String getChannelState() {
      return this.channelState;
   }

   public void setChannelState(String channelState) {
      this.channelState = channelState;
   }

   public String getPeerIpAddress() {
      return this.peerIpAddress;
   }

   public void setPeerIpAddress(String peerIpAddress) {
      this.peerIpAddress = peerIpAddress;
   }

   public String getLocalIpAddress() {
      return this.localIpAddress;
   }

   public void setLocalIpAddress(String localIpAddress) {
      this.localIpAddress = localIpAddress;
   }

   public List<String> getPeerSubnets() {
      return this.peerSubnets;
   }

   public void setPeerSubnets(List<String> peerSubnets) {
      this.peerSubnets = peerSubnets;
   }

   public String getPeerId() {
      return this.peerId;
   }

   public void setPeerId(String peerId) {
      this.peerId = peerId;
   }

   public String getLastInformationalMessage() {
      return this.lastInformationalMessage;
   }

   public void setLastInformationalMessage(String lastInformationalMessage) {
      this.lastInformationalMessage = lastInformationalMessage;
   }

   public List<String> getLocalSubnets() {
      return this.localSubnets;
   }

   public void setLocalSubnets(List<String> localSubnets) {
      this.localSubnets = localSubnets;
   }

   public StructType _getType() {
      return StructDefinitions.ipsecSiteIKEStatus;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("channelStatus", BindingsUtil.toDataValue(this.channelStatus, this._getType().getField("channelStatus")));
      structValue.setField("channelState", BindingsUtil.toDataValue(this.channelState, this._getType().getField("channelState")));
      structValue.setField("peerIpAddress", BindingsUtil.toDataValue(this.peerIpAddress, this._getType().getField("peerIpAddress")));
      structValue.setField("localIpAddress", BindingsUtil.toDataValue(this.localIpAddress, this._getType().getField("localIpAddress")));
      structValue.setField("peerSubnets", BindingsUtil.toDataValue(this.peerSubnets, this._getType().getField("peerSubnets")));
      structValue.setField("peerId", BindingsUtil.toDataValue(this.peerId, this._getType().getField("peerId")));
      structValue.setField("lastInformationalMessage", BindingsUtil.toDataValue(this.lastInformationalMessage, this._getType().getField("lastInformationalMessage")));
      structValue.setField("localSubnets", BindingsUtil.toDataValue(this.localSubnets, this._getType().getField("localSubnets")));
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
      return StructDefinitions.ipsecSiteIKEStatus;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static IpsecSiteIKEStatus _newInstance(StructValue structValue) {
      return new IpsecSiteIKEStatus(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.ipsecSiteIKEStatus.getName());
   }

   public static final class Builder {
      private String channelStatus;
      private String channelState;
      private String peerIpAddress;
      private String localIpAddress;
      private List<String> peerSubnets;
      private String peerId;
      private String lastInformationalMessage;
      private List<String> localSubnets;

      public IpsecSiteIKEStatus.Builder setChannelStatus(String channelStatus) {
         this.channelStatus = channelStatus;
         return this;
      }

      public IpsecSiteIKEStatus.Builder setChannelState(String channelState) {
         this.channelState = channelState;
         return this;
      }

      public IpsecSiteIKEStatus.Builder setPeerIpAddress(String peerIpAddress) {
         this.peerIpAddress = peerIpAddress;
         return this;
      }

      public IpsecSiteIKEStatus.Builder setLocalIpAddress(String localIpAddress) {
         this.localIpAddress = localIpAddress;
         return this;
      }

      public IpsecSiteIKEStatus.Builder setPeerSubnets(List<String> peerSubnets) {
         this.peerSubnets = peerSubnets;
         return this;
      }

      public IpsecSiteIKEStatus.Builder setPeerId(String peerId) {
         this.peerId = peerId;
         return this;
      }

      public IpsecSiteIKEStatus.Builder setLastInformationalMessage(String lastInformationalMessage) {
         this.lastInformationalMessage = lastInformationalMessage;
         return this;
      }

      public IpsecSiteIKEStatus.Builder setLocalSubnets(List<String> localSubnets) {
         this.localSubnets = localSubnets;
         return this;
      }

      public IpsecSiteIKEStatus build() {
         IpsecSiteIKEStatus result = new IpsecSiteIKEStatus();
         result.setChannelStatus(this.channelStatus);
         result.setChannelState(this.channelState);
         result.setPeerIpAddress(this.peerIpAddress);
         result.setLocalIpAddress(this.localIpAddress);
         result.setPeerSubnets(this.peerSubnets);
         result.setPeerId(this.peerId);
         result.setLastInformationalMessage(this.lastInformationalMessage);
         result.setLocalSubnets(this.localSubnets);
         return result;
      }
   }
}
