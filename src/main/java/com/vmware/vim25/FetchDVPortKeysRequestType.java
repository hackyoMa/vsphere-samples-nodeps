package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FetchDVPortKeysRequestType",
   propOrder = {"_this", "criteria"}
)
public class FetchDVPortKeysRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected DistributedVirtualSwitchPortCriteria criteria;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public DistributedVirtualSwitchPortCriteria getCriteria() {
      return this.criteria;
   }

   public void setCriteria(DistributedVirtualSwitchPortCriteria var1) {
      this.criteria = var1;
   }
}
