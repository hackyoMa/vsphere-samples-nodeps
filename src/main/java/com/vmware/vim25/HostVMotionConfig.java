package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVMotionConfig",
   propOrder = {"vmotionNicKey", "enabled"}
)
public class HostVMotionConfig extends DynamicData {
   protected String vmotionNicKey;
   protected boolean enabled;

   public String getVmotionNicKey() {
      return this.vmotionNicKey;
   }

   public void setVmotionNicKey(String var1) {
      this.vmotionNicKey = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }
}
