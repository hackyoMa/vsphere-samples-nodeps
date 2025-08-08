package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ValidateHostRequestType",
   propOrder = {"_this", "ovfDescriptor", "host", "vhp"}
)
public class ValidateHostRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String ovfDescriptor;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected OvfValidateHostParams vhp;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getOvfDescriptor() {
      return this.ovfDescriptor;
   }

   public void setOvfDescriptor(String var1) {
      this.ovfDescriptor = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public OvfValidateHostParams getVhp() {
      return this.vhp;
   }

   public void setVhp(OvfValidateHostParams var1) {
      this.vhp = var1;
   }
}
