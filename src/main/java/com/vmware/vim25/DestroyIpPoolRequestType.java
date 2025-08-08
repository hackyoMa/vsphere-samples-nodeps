package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DestroyIpPoolRequestType",
   propOrder = {"_this", "dc", "id", "force"}
)
public class DestroyIpPoolRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference dc;
   protected int id;
   protected boolean force;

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

   public int getId() {
      return this.id;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public boolean isForce() {
      return this.force;
   }

   public void setForce(boolean var1) {
      this.force = var1;
   }
}
