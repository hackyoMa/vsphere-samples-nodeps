package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerformDvsProductSpecOperationRequestType",
   propOrder = {"_this", "operation", "productSpec"}
)
public class PerformDvsProductSpecOperationRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String operation;
   protected DistributedVirtualSwitchProductSpec productSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }

   public DistributedVirtualSwitchProductSpec getProductSpec() {
      return this.productSpec;
   }

   public void setProductSpec(DistributedVirtualSwitchProductSpec var1) {
      this.productSpec = var1;
   }
}
