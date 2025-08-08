package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DiscoverFcoeHbasRequestType",
   propOrder = {"_this", "fcoeSpec"}
)
public class DiscoverFcoeHbasRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected FcoeConfigFcoeSpecification fcoeSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public FcoeConfigFcoeSpecification getFcoeSpec() {
      return this.fcoeSpec;
   }

   public void setFcoeSpec(FcoeConfigFcoeSpecification var1) {
      this.fcoeSpec = var1;
   }
}
