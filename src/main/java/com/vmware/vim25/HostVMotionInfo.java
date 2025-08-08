package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVMotionInfo",
   propOrder = {"netConfig", "ipConfig"}
)
public class HostVMotionInfo extends DynamicData {
   protected HostVMotionNetConfig netConfig;
   protected HostIpConfig ipConfig;

   public HostVMotionNetConfig getNetConfig() {
      return this.netConfig;
   }

   public void setNetConfig(HostVMotionNetConfig var1) {
      this.netConfig = var1;
   }

   public HostIpConfig getIpConfig() {
      return this.ipConfig;
   }

   public void setIpConfig(HostIpConfig var1) {
      this.ipConfig = var1;
   }
}
