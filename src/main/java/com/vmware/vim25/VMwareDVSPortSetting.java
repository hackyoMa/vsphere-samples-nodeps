package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSPortSetting",
   propOrder = {"vlan", "qosTag", "uplinkTeamingPolicy", "securityPolicy", "ipfixEnabled", "txUplink", "lacpPolicy", "macManagementPolicy"}
)
public class VMwareDVSPortSetting extends DVPortSetting {
   protected VmwareDistributedVirtualSwitchVlanSpec vlan;
   protected IntPolicy qosTag;
   protected VmwareUplinkPortTeamingPolicy uplinkTeamingPolicy;
   protected DVSSecurityPolicy securityPolicy;
   protected BoolPolicy ipfixEnabled;
   protected BoolPolicy txUplink;
   protected VMwareUplinkLacpPolicy lacpPolicy;
   protected DVSMacManagementPolicy macManagementPolicy;

   public VmwareDistributedVirtualSwitchVlanSpec getVlan() {
      return this.vlan;
   }

   public void setVlan(VmwareDistributedVirtualSwitchVlanSpec var1) {
      this.vlan = var1;
   }

   public IntPolicy getQosTag() {
      return this.qosTag;
   }

   public void setQosTag(IntPolicy var1) {
      this.qosTag = var1;
   }

   public VmwareUplinkPortTeamingPolicy getUplinkTeamingPolicy() {
      return this.uplinkTeamingPolicy;
   }

   public void setUplinkTeamingPolicy(VmwareUplinkPortTeamingPolicy var1) {
      this.uplinkTeamingPolicy = var1;
   }

   public DVSSecurityPolicy getSecurityPolicy() {
      return this.securityPolicy;
   }

   public void setSecurityPolicy(DVSSecurityPolicy var1) {
      this.securityPolicy = var1;
   }

   public BoolPolicy getIpfixEnabled() {
      return this.ipfixEnabled;
   }

   public void setIpfixEnabled(BoolPolicy var1) {
      this.ipfixEnabled = var1;
   }

   public BoolPolicy getTxUplink() {
      return this.txUplink;
   }

   public void setTxUplink(BoolPolicy var1) {
      this.txUplink = var1;
   }

   public VMwareUplinkLacpPolicy getLacpPolicy() {
      return this.lacpPolicy;
   }

   public void setLacpPolicy(VMwareUplinkLacpPolicy var1) {
      this.lacpPolicy = var1;
   }

   public DVSMacManagementPolicy getMacManagementPolicy() {
      return this.macManagementPolicy;
   }

   public void setMacManagementPolicy(DVSMacManagementPolicy var1) {
      this.macManagementPolicy = var1;
   }
}
