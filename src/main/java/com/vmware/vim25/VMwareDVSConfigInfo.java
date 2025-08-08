package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareDVSConfigInfo",
   propOrder = {"vspanSession", "pvlanConfig", "maxMtu", "linkDiscoveryProtocolConfig", "ipfixConfig", "lacpGroupConfig", "lacpApiVersion", "multicastFilteringMode"}
)
public class VMwareDVSConfigInfo extends DVSConfigInfo {
   protected List<VMwareVspanSession> vspanSession;
   protected List<VMwareDVSPvlanMapEntry> pvlanConfig;
   protected int maxMtu;
   protected LinkDiscoveryProtocolConfig linkDiscoveryProtocolConfig;
   protected VMwareIpfixConfig ipfixConfig;
   protected List<VMwareDvsLacpGroupConfig> lacpGroupConfig;
   protected String lacpApiVersion;
   protected String multicastFilteringMode;

   public List<VMwareVspanSession> getVspanSession() {
      if (this.vspanSession == null) {
         this.vspanSession = new ArrayList();
      }

      return this.vspanSession;
   }

   public List<VMwareDVSPvlanMapEntry> getPvlanConfig() {
      if (this.pvlanConfig == null) {
         this.pvlanConfig = new ArrayList();
      }

      return this.pvlanConfig;
   }

   public int getMaxMtu() {
      return this.maxMtu;
   }

   public void setMaxMtu(int var1) {
      this.maxMtu = var1;
   }

   public LinkDiscoveryProtocolConfig getLinkDiscoveryProtocolConfig() {
      return this.linkDiscoveryProtocolConfig;
   }

   public void setLinkDiscoveryProtocolConfig(LinkDiscoveryProtocolConfig var1) {
      this.linkDiscoveryProtocolConfig = var1;
   }

   public VMwareIpfixConfig getIpfixConfig() {
      return this.ipfixConfig;
   }

   public void setIpfixConfig(VMwareIpfixConfig var1) {
      this.ipfixConfig = var1;
   }

   public List<VMwareDvsLacpGroupConfig> getLacpGroupConfig() {
      if (this.lacpGroupConfig == null) {
         this.lacpGroupConfig = new ArrayList();
      }

      return this.lacpGroupConfig;
   }

   public String getLacpApiVersion() {
      return this.lacpApiVersion;
   }

   public void setLacpApiVersion(String var1) {
      this.lacpApiVersion = var1;
   }

   public String getMulticastFilteringMode() {
      return this.multicastFilteringMode;
   }

   public void setMulticastFilteringMode(String var1) {
      this.multicastFilteringMode = var1;
   }
}
