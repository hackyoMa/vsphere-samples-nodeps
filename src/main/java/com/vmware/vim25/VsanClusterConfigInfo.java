package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanClusterConfigInfo",
   propOrder = {"enabled", "defaultConfig"}
)
public class VsanClusterConfigInfo extends DynamicData {
   protected Boolean enabled;
   protected VsanClusterConfigInfoHostDefaultInfo defaultConfig;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public VsanClusterConfigInfoHostDefaultInfo getDefaultConfig() {
      return this.defaultConfig;
   }

   public void setDefaultConfig(VsanClusterConfigInfoHostDefaultInfo var1) {
      this.defaultConfig = var1;
   }
}
