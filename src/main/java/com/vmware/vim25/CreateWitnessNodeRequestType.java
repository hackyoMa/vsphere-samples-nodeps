package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "createWitnessNodeRequestType",
   propOrder = {"_this", "witnessDeploymentSpec", "sourceVcSpec"}
)
public class CreateWitnessNodeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected NodeDeploymentSpec witnessDeploymentSpec;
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

   public NodeDeploymentSpec getWitnessDeploymentSpec() {
      return this.witnessDeploymentSpec;
   }

   public void setWitnessDeploymentSpec(NodeDeploymentSpec var1) {
      this.witnessDeploymentSpec = var1;
   }

   public SourceNodeSpec getSourceVcSpec() {
      return this.sourceVcSpec;
   }

   public void setSourceVcSpec(SourceNodeSpec var1) {
      this.sourceVcSpec = var1;
   }
}
