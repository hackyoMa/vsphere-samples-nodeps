package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateDescriptorRequestType",
   propOrder = {"_this", "obj", "cdp"}
)
public class CreateDescriptorRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference obj;
   @XmlElement(
      required = true
   )
   protected OvfCreateDescriptorParams cdp;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getObj() {
      return this.obj;
   }

   public void setObj(ManagedObjectReference var1) {
      this.obj = var1;
   }

   public OvfCreateDescriptorParams getCdp() {
      return this.cdp;
   }

   public void setCdp(OvfCreateDescriptorParams var1) {
      this.cdp = var1;
   }
}
