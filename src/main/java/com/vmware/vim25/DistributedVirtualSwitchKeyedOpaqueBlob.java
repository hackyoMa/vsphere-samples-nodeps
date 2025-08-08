package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchKeyedOpaqueBlob",
   propOrder = {"key", "opaqueData"}
)
public class DistributedVirtualSwitchKeyedOpaqueBlob extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String opaqueData;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getOpaqueData() {
      return this.opaqueData;
   }

   public void setOpaqueData(String var1) {
      this.opaqueData = var1;
   }
}
