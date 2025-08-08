package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestRegKeyNameSpec",
   propOrder = {"registryPath", "wowBitness"}
)
public class GuestRegKeyNameSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String registryPath;
   @XmlElement(
      required = true
   )
   protected String wowBitness;

   public String getRegistryPath() {
      return this.registryPath;
   }

   public void setRegistryPath(String var1) {
      this.registryPath = var1;
   }

   public String getWowBitness() {
      return this.wowBitness;
   }

   public void setWowBitness(String var1) {
      this.wowBitness = var1;
   }
}
