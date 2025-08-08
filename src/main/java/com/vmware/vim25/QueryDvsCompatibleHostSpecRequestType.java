package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryDvsCompatibleHostSpecRequestType",
   propOrder = {"_this", "switchProductSpec"}
)
public class QueryDvsCompatibleHostSpecRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected DistributedVirtualSwitchProductSpec switchProductSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public DistributedVirtualSwitchProductSpec getSwitchProductSpec() {
      return this.switchProductSpec;
   }

   public void setSwitchProductSpec(DistributedVirtualSwitchProductSpec var1) {
      this.switchProductSpec = var1;
   }
}
