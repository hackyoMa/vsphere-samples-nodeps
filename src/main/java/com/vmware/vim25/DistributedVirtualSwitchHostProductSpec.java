package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchHostProductSpec",
   propOrder = {"productLineId", "version"}
)
public class DistributedVirtualSwitchHostProductSpec extends DynamicData {
   protected String productLineId;
   protected String version;

   public String getProductLineId() {
      return this.productLineId;
   }

   public void setProductLineId(String var1) {
      this.productLineId = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }
}
