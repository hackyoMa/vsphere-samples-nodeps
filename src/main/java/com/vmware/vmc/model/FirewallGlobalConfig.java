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

public final class FirewallGlobalConfig implements Serializable, StaticStructure {
   private static final long serialVersionUID = 1L;
   private Boolean tcpAllowOutOfWindowPackets;
   private Long udpTimeout;
   private Long ipGenericTimeout;
   private Boolean tcpPickOngoingConnections;
   private Long tcpTimeoutOpen;
   private Long tcpTimeoutClose;
   private Long icmp6Timeout;
   private Boolean dropIcmpReplays;
   private Boolean logIcmpErrors;
   private Boolean tcpSendResetForClosedVsePorts;
   private Boolean dropInvalidTraffic;
   private Boolean enableSynFloodProtection;
   private Long icmpTimeout;
   private Long tcpTimeoutEstablished;
   private Boolean logInvalidTraffic;
   protected final StructValue __dynamicStructureFields;

   public FirewallGlobalConfig() {
      this(createEmptyStructValue());
   }

   protected FirewallGlobalConfig(StructValue __dynamicStructureFields) {
      Validate.notNull(__dynamicStructureFields);
      this.__dynamicStructureFields = __dynamicStructureFields;
   }

   public Boolean getTcpAllowOutOfWindowPackets() {
      return this.tcpAllowOutOfWindowPackets;
   }

   public void setTcpAllowOutOfWindowPackets(Boolean tcpAllowOutOfWindowPackets) {
      this.tcpAllowOutOfWindowPackets = tcpAllowOutOfWindowPackets;
   }

   public Long getUdpTimeout() {
      return this.udpTimeout;
   }

   public void setUdpTimeout(Long udpTimeout) {
      this.udpTimeout = udpTimeout;
   }

   public Long getIpGenericTimeout() {
      return this.ipGenericTimeout;
   }

   public void setIpGenericTimeout(Long ipGenericTimeout) {
      this.ipGenericTimeout = ipGenericTimeout;
   }

   public Boolean getTcpPickOngoingConnections() {
      return this.tcpPickOngoingConnections;
   }

   public void setTcpPickOngoingConnections(Boolean tcpPickOngoingConnections) {
      this.tcpPickOngoingConnections = tcpPickOngoingConnections;
   }

   public Long getTcpTimeoutOpen() {
      return this.tcpTimeoutOpen;
   }

   public void setTcpTimeoutOpen(Long tcpTimeoutOpen) {
      this.tcpTimeoutOpen = tcpTimeoutOpen;
   }

   public Long getTcpTimeoutClose() {
      return this.tcpTimeoutClose;
   }

   public void setTcpTimeoutClose(Long tcpTimeoutClose) {
      this.tcpTimeoutClose = tcpTimeoutClose;
   }

   public Long getIcmp6Timeout() {
      return this.icmp6Timeout;
   }

   public void setIcmp6Timeout(Long icmp6Timeout) {
      this.icmp6Timeout = icmp6Timeout;
   }

   public Boolean getDropIcmpReplays() {
      return this.dropIcmpReplays;
   }

   public void setDropIcmpReplays(Boolean dropIcmpReplays) {
      this.dropIcmpReplays = dropIcmpReplays;
   }

   public Boolean getLogIcmpErrors() {
      return this.logIcmpErrors;
   }

   public void setLogIcmpErrors(Boolean logIcmpErrors) {
      this.logIcmpErrors = logIcmpErrors;
   }

   public Boolean getTcpSendResetForClosedVsePorts() {
      return this.tcpSendResetForClosedVsePorts;
   }

   public void setTcpSendResetForClosedVsePorts(Boolean tcpSendResetForClosedVsePorts) {
      this.tcpSendResetForClosedVsePorts = tcpSendResetForClosedVsePorts;
   }

   public Boolean getDropInvalidTraffic() {
      return this.dropInvalidTraffic;
   }

   public void setDropInvalidTraffic(Boolean dropInvalidTraffic) {
      this.dropInvalidTraffic = dropInvalidTraffic;
   }

   public Boolean getEnableSynFloodProtection() {
      return this.enableSynFloodProtection;
   }

   public void setEnableSynFloodProtection(Boolean enableSynFloodProtection) {
      this.enableSynFloodProtection = enableSynFloodProtection;
   }

   public Long getIcmpTimeout() {
      return this.icmpTimeout;
   }

   public void setIcmpTimeout(Long icmpTimeout) {
      this.icmpTimeout = icmpTimeout;
   }

   public Long getTcpTimeoutEstablished() {
      return this.tcpTimeoutEstablished;
   }

   public void setTcpTimeoutEstablished(Long tcpTimeoutEstablished) {
      this.tcpTimeoutEstablished = tcpTimeoutEstablished;
   }

   public Boolean getLogInvalidTraffic() {
      return this.logInvalidTraffic;
   }

   public void setLogInvalidTraffic(Boolean logInvalidTraffic) {
      this.logInvalidTraffic = logInvalidTraffic;
   }

   public StructType _getType() {
      return StructDefinitions.firewallGlobalConfig;
   }

   public StructValue _getDataValue() {
      StructValue dataValue = this.__dynamicStructureFields.copy();
      this._updateDataValue(dataValue);
      return dataValue;
   }

   protected void _updateDataValue(StructValue structValue) {
      structValue.setField("tcpAllowOutOfWindowPackets", BindingsUtil.toDataValue(this.tcpAllowOutOfWindowPackets, this._getType().getField("tcpAllowOutOfWindowPackets")));
      structValue.setField("udpTimeout", BindingsUtil.toDataValue(this.udpTimeout, this._getType().getField("udpTimeout")));
      structValue.setField("ipGenericTimeout", BindingsUtil.toDataValue(this.ipGenericTimeout, this._getType().getField("ipGenericTimeout")));
      structValue.setField("tcpPickOngoingConnections", BindingsUtil.toDataValue(this.tcpPickOngoingConnections, this._getType().getField("tcpPickOngoingConnections")));
      structValue.setField("tcpTimeoutOpen", BindingsUtil.toDataValue(this.tcpTimeoutOpen, this._getType().getField("tcpTimeoutOpen")));
      structValue.setField("tcpTimeoutClose", BindingsUtil.toDataValue(this.tcpTimeoutClose, this._getType().getField("tcpTimeoutClose")));
      structValue.setField("icmp6Timeout", BindingsUtil.toDataValue(this.icmp6Timeout, this._getType().getField("icmp6Timeout")));
      structValue.setField("dropIcmpReplays", BindingsUtil.toDataValue(this.dropIcmpReplays, this._getType().getField("dropIcmpReplays")));
      structValue.setField("logIcmpErrors", BindingsUtil.toDataValue(this.logIcmpErrors, this._getType().getField("logIcmpErrors")));
      structValue.setField("tcpSendResetForClosedVsePorts", BindingsUtil.toDataValue(this.tcpSendResetForClosedVsePorts, this._getType().getField("tcpSendResetForClosedVsePorts")));
      structValue.setField("dropInvalidTraffic", BindingsUtil.toDataValue(this.dropInvalidTraffic, this._getType().getField("dropInvalidTraffic")));
      structValue.setField("enableSynFloodProtection", BindingsUtil.toDataValue(this.enableSynFloodProtection, this._getType().getField("enableSynFloodProtection")));
      structValue.setField("icmpTimeout", BindingsUtil.toDataValue(this.icmpTimeout, this._getType().getField("icmpTimeout")));
      structValue.setField("tcpTimeoutEstablished", BindingsUtil.toDataValue(this.tcpTimeoutEstablished, this._getType().getField("tcpTimeoutEstablished")));
      structValue.setField("logInvalidTraffic", BindingsUtil.toDataValue(this.logInvalidTraffic, this._getType().getField("logInvalidTraffic")));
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
      return StructDefinitions.firewallGlobalConfig;
   }

   public String _getCanonicalName() {
      return this.__dynamicStructureFields.getName();
   }

   public static String _getCanonicalTypeName() {
      return _getClassType().getName();
   }

   public static FirewallGlobalConfig _newInstance(StructValue structValue) {
      return new FirewallGlobalConfig(structValue);
   }

   private static StructValue createEmptyStructValue() {
      return new StructValue(StructDefinitions.firewallGlobalConfig.getName());
   }

   public static final class Builder {
      private Boolean tcpAllowOutOfWindowPackets;
      private Long udpTimeout;
      private Long ipGenericTimeout;
      private Boolean tcpPickOngoingConnections;
      private Long tcpTimeoutOpen;
      private Long tcpTimeoutClose;
      private Long icmp6Timeout;
      private Boolean dropIcmpReplays;
      private Boolean logIcmpErrors;
      private Boolean tcpSendResetForClosedVsePorts;
      private Boolean dropInvalidTraffic;
      private Boolean enableSynFloodProtection;
      private Long icmpTimeout;
      private Long tcpTimeoutEstablished;
      private Boolean logInvalidTraffic;

      public FirewallGlobalConfig.Builder setTcpAllowOutOfWindowPackets(Boolean tcpAllowOutOfWindowPackets) {
         this.tcpAllowOutOfWindowPackets = tcpAllowOutOfWindowPackets;
         return this;
      }

      public FirewallGlobalConfig.Builder setUdpTimeout(Long udpTimeout) {
         this.udpTimeout = udpTimeout;
         return this;
      }

      public FirewallGlobalConfig.Builder setIpGenericTimeout(Long ipGenericTimeout) {
         this.ipGenericTimeout = ipGenericTimeout;
         return this;
      }

      public FirewallGlobalConfig.Builder setTcpPickOngoingConnections(Boolean tcpPickOngoingConnections) {
         this.tcpPickOngoingConnections = tcpPickOngoingConnections;
         return this;
      }

      public FirewallGlobalConfig.Builder setTcpTimeoutOpen(Long tcpTimeoutOpen) {
         this.tcpTimeoutOpen = tcpTimeoutOpen;
         return this;
      }

      public FirewallGlobalConfig.Builder setTcpTimeoutClose(Long tcpTimeoutClose) {
         this.tcpTimeoutClose = tcpTimeoutClose;
         return this;
      }

      public FirewallGlobalConfig.Builder setIcmp6Timeout(Long icmp6Timeout) {
         this.icmp6Timeout = icmp6Timeout;
         return this;
      }

      public FirewallGlobalConfig.Builder setDropIcmpReplays(Boolean dropIcmpReplays) {
         this.dropIcmpReplays = dropIcmpReplays;
         return this;
      }

      public FirewallGlobalConfig.Builder setLogIcmpErrors(Boolean logIcmpErrors) {
         this.logIcmpErrors = logIcmpErrors;
         return this;
      }

      public FirewallGlobalConfig.Builder setTcpSendResetForClosedVsePorts(Boolean tcpSendResetForClosedVsePorts) {
         this.tcpSendResetForClosedVsePorts = tcpSendResetForClosedVsePorts;
         return this;
      }

      public FirewallGlobalConfig.Builder setDropInvalidTraffic(Boolean dropInvalidTraffic) {
         this.dropInvalidTraffic = dropInvalidTraffic;
         return this;
      }

      public FirewallGlobalConfig.Builder setEnableSynFloodProtection(Boolean enableSynFloodProtection) {
         this.enableSynFloodProtection = enableSynFloodProtection;
         return this;
      }

      public FirewallGlobalConfig.Builder setIcmpTimeout(Long icmpTimeout) {
         this.icmpTimeout = icmpTimeout;
         return this;
      }

      public FirewallGlobalConfig.Builder setTcpTimeoutEstablished(Long tcpTimeoutEstablished) {
         this.tcpTimeoutEstablished = tcpTimeoutEstablished;
         return this;
      }

      public FirewallGlobalConfig.Builder setLogInvalidTraffic(Boolean logInvalidTraffic) {
         this.logInvalidTraffic = logInvalidTraffic;
         return this;
      }

      public FirewallGlobalConfig build() {
         FirewallGlobalConfig result = new FirewallGlobalConfig();
         result.setTcpAllowOutOfWindowPackets(this.tcpAllowOutOfWindowPackets);
         result.setUdpTimeout(this.udpTimeout);
         result.setIpGenericTimeout(this.ipGenericTimeout);
         result.setTcpPickOngoingConnections(this.tcpPickOngoingConnections);
         result.setTcpTimeoutOpen(this.tcpTimeoutOpen);
         result.setTcpTimeoutClose(this.tcpTimeoutClose);
         result.setIcmp6Timeout(this.icmp6Timeout);
         result.setDropIcmpReplays(this.dropIcmpReplays);
         result.setLogIcmpErrors(this.logIcmpErrors);
         result.setTcpSendResetForClosedVsePorts(this.tcpSendResetForClosedVsePorts);
         result.setDropInvalidTraffic(this.dropInvalidTraffic);
         result.setEnableSynFloodProtection(this.enableSynFloodProtection);
         result.setIcmpTimeout(this.icmpTimeout);
         result.setTcpTimeoutEstablished(this.tcpTimeoutEstablished);
         result.setLogInvalidTraffic(this.logInvalidTraffic);
         return result;
      }
   }
}
