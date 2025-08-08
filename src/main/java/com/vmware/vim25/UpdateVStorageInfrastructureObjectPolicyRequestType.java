package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateVStorageInfrastructureObjectPolicyRequestType",
   propOrder = {"_this", "spec"}
)
public class UpdateVStorageInfrastructureObjectPolicyRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected VslmInfrastructureObjectPolicySpec spec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public VslmInfrastructureObjectPolicySpec getSpec() {
      return this.spec;
   }

   public void setSpec(VslmInfrastructureObjectPolicySpec var1) {
      this.spec = var1;
   }
}
