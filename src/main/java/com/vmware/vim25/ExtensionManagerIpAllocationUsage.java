package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExtensionManagerIpAllocationUsage",
   propOrder = {"extensionKey", "numAddresses"}
)
public class ExtensionManagerIpAllocationUsage extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String extensionKey;
   protected int numAddresses;

   public String getExtensionKey() {
      return this.extensionKey;
   }

   public void setExtensionKey(String var1) {
      this.extensionKey = var1;
   }

   public int getNumAddresses() {
      return this.numAddresses;
   }

   public void setNumAddresses(int var1) {
      this.numAddresses = var1;
   }
}
