package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSCreateSpec",
   propOrder = {"configSpec", "productInfo", "capability"}
)
public class DVSCreateSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected DVSConfigSpec configSpec;
   protected DistributedVirtualSwitchProductSpec productInfo;
   protected DVSCapability capability;

   public DVSConfigSpec getConfigSpec() {
      return this.configSpec;
   }

   public void setConfigSpec(DVSConfigSpec var1) {
      this.configSpec = var1;
   }

   public DistributedVirtualSwitchProductSpec getProductInfo() {
      return this.productInfo;
   }

   public void setProductInfo(DistributedVirtualSwitchProductSpec var1) {
      this.productInfo = var1;
   }

   public DVSCapability getCapability() {
      return this.capability;
   }

   public void setCapability(DVSCapability var1) {
      this.capability = var1;
   }
}
