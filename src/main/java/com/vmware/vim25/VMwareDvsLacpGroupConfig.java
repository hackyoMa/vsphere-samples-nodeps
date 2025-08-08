package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDvsLacpGroupConfig",
   propOrder = {"key", "name", "mode", "uplinkNum", "loadbalanceAlgorithm", "vlan", "ipfix", "uplinkName", "uplinkPortKey"}
)
public class VMwareDvsLacpGroupConfig extends DynamicData {
   protected String key;
   protected String name;
   protected String mode;
   protected Integer uplinkNum;
   protected String loadbalanceAlgorithm;
   protected VMwareDvsLagVlanConfig vlan;
   protected VMwareDvsLagIpfixConfig ipfix;
   protected List<String> uplinkName;
   protected List<String> uplinkPortKey;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getMode() {
      return this.mode;
   }

   public void setMode(String var1) {
      this.mode = var1;
   }

   public Integer getUplinkNum() {
      return this.uplinkNum;
   }

   public void setUplinkNum(Integer var1) {
      this.uplinkNum = var1;
   }

   public String getLoadbalanceAlgorithm() {
      return this.loadbalanceAlgorithm;
   }

   public void setLoadbalanceAlgorithm(String var1) {
      this.loadbalanceAlgorithm = var1;
   }

   public VMwareDvsLagVlanConfig getVlan() {
      return this.vlan;
   }

   public void setVlan(VMwareDvsLagVlanConfig var1) {
      this.vlan = var1;
   }

   public VMwareDvsLagIpfixConfig getIpfix() {
      return this.ipfix;
   }

   public void setIpfix(VMwareDvsLagIpfixConfig var1) {
      this.ipfix = var1;
   }

   public List<String> getUplinkName() {
      if (this.uplinkName == null) {
         this.uplinkName = new ArrayList();
      }

      return this.uplinkName;
   }

   public List<String> getUplinkPortKey() {
      if (this.uplinkPortKey == null) {
         this.uplinkPortKey = new ArrayList();
      }

      return this.uplinkPortKey;
   }
}
