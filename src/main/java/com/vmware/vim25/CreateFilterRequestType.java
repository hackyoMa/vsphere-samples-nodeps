package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateFilterRequestType",
   propOrder = {"_this", "spec", "partialUpdates"}
)
public class CreateFilterRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected PropertyFilterSpec spec;
   protected boolean partialUpdates;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public PropertyFilterSpec getSpec() {
      return this.spec;
   }

   public void setSpec(PropertyFilterSpec var1) {
      this.spec = var1;
   }

   public boolean isPartialUpdates() {
      return this.partialUpdates;
   }

   public void setPartialUpdates(boolean var1) {
      this.partialUpdates = var1;
   }
}
