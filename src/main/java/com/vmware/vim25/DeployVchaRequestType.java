package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "deployVchaRequestType",
   propOrder = {"_this", "deploymentSpec"}
)
public class DeployVchaRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected VchaClusterDeploymentSpec deploymentSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public VchaClusterDeploymentSpec getDeploymentSpec() {
      return this.deploymentSpec;
   }

   public void setDeploymentSpec(VchaClusterDeploymentSpec var1) {
      this.deploymentSpec = var1;
   }
}
