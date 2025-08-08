package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsUpgradeAvailableEvent",
   propOrder = {"productInfo"}
)
public class DvsUpgradeAvailableEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected DistributedVirtualSwitchProductSpec productInfo;

   public DistributedVirtualSwitchProductSpec getProductInfo() {
      return this.productInfo;
   }

   public void setProductInfo(DistributedVirtualSwitchProductSpec var1) {
      this.productInfo = var1;
   }
}
