package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVFlashManagerVFlashConfigInfo",
   propOrder = {"vFlashResourceConfigInfo", "vFlashCacheConfigInfo"}
)
public class HostVFlashManagerVFlashConfigInfo extends DynamicData {
   protected HostVFlashManagerVFlashResourceConfigInfo vFlashResourceConfigInfo;
   protected HostVFlashManagerVFlashCacheConfigInfo vFlashCacheConfigInfo;

   public HostVFlashManagerVFlashResourceConfigInfo getVFlashResourceConfigInfo() {
      return this.vFlashResourceConfigInfo;
   }

   public void setVFlashResourceConfigInfo(HostVFlashManagerVFlashResourceConfigInfo var1) {
      this.vFlashResourceConfigInfo = var1;
   }

   public HostVFlashManagerVFlashCacheConfigInfo getVFlashCacheConfigInfo() {
      return this.vFlashCacheConfigInfo;
   }

   public void setVFlashCacheConfigInfo(HostVFlashManagerVFlashCacheConfigInfo var1) {
      this.vFlashCacheConfigInfo = var1;
   }
}
