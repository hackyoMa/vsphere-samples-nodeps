package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IpPoolManagerIpAllocation",
   propOrder = {"ipAddress", "allocationId"}
)
public class IpPoolManagerIpAllocation extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   @XmlElement(
      required = true
   )
   protected String allocationId;

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   public String getAllocationId() {
      return this.allocationId;
   }

   public void setAllocationId(String var1) {
      this.allocationId = var1;
   }
}
