package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateIpPoolRequestType",
   propOrder = {"_this", "dc", "pool"}
)
public class CreateIpPoolRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference dc;
   @XmlElement(
      required = true
   )
   protected IpPool pool;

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

   public IpPool getPool() {
      return this.pool;
   }

   public void setPool(IpPool var1) {
      this.pool = var1;
   }
}
