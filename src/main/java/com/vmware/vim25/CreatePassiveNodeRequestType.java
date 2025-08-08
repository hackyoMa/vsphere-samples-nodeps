package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "createPassiveNodeRequestType",
   propOrder = {"_this", "passiveDeploymentSpec", "sourceVcSpec"}
)
public class CreatePassiveNodeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected PassiveNodeDeploymentSpec passiveDeploymentSpec;
   @XmlElement(
      required = true
   )
   protected SourceNodeSpec sourceVcSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public PassiveNodeDeploymentSpec getPassiveDeploymentSpec() {
      return this.passiveDeploymentSpec;
   }

   public void setPassiveDeploymentSpec(PassiveNodeDeploymentSpec var1) {
      this.passiveDeploymentSpec = var1;
   }

   public SourceNodeSpec getSourceVcSpec() {
      return this.sourceVcSpec;
   }

   public void setSourceVcSpec(SourceNodeSpec var1) {
      this.sourceVcSpec = var1;
   }
}
