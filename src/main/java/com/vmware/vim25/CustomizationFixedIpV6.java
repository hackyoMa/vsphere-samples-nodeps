package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationFixedIpV6",
   propOrder = {"ipAddress", "subnetMask"}
)
public class CustomizationFixedIpV6 extends CustomizationIpV6Generator {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   protected int subnetMask;

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   public int getSubnetMask() {
      return this.subnetMask;
   }

   public void setSubnetMask(int var1) {
      this.subnetMask = var1;
   }
}
