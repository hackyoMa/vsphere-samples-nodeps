package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AllocateIpv4AddressRequestType",
   propOrder = {"_this", "dc", "poolId", "allocationId"}
)
public class AllocateIpv4AddressRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference dc;
   protected int poolId;
   @XmlElement(
      required = true
   )
   protected String allocationId;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getDc() {
      return this.dc;
   }

   public void setDc(ManagedObjectReference var1) {
      this.dc = var1;
   }

   public int getPoolId() {
      return this.poolId;
   }

   public void setPoolId(int var1) {
      this.poolId = var1;
   }

   public String getAllocationId() {
      return this.allocationId;
   }

   public void setAllocationId(String var1) {
      this.allocationId = var1;
   }
}
