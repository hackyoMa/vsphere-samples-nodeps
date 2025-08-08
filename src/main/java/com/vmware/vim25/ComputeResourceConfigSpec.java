package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComputeResourceConfigSpec",
   propOrder = {"vmSwapPlacement", "spbmEnabled", "defaultHardwareVersionKey"}
)
@XmlSeeAlso({ClusterConfigSpecEx.class})
public class ComputeResourceConfigSpec extends DynamicData {
   protected String vmSwapPlacement;
   protected Boolean spbmEnabled;
   protected String defaultHardwareVersionKey;

   public String getVmSwapPlacement() {
      return this.vmSwapPlacement;
   }

   public void setVmSwapPlacement(String var1) {
      this.vmSwapPlacement = var1;
   }

   public Boolean isSpbmEnabled() {
      return this.spbmEnabled;
   }

   public void setSpbmEnabled(Boolean var1) {
      this.spbmEnabled = var1;
   }

   public String getDefaultHardwareVersionKey() {
      return this.defaultHardwareVersionKey;
   }

   public void setDefaultHardwareVersionKey(String var1) {
      this.defaultHardwareVersionKey = var1;
   }
}
