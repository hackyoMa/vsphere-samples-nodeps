package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "prepareVchaRequestType",
   propOrder = {"_this", "networkSpec"}
)
public class PrepareVchaRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected VchaClusterNetworkSpec networkSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public VchaClusterNetworkSpec getNetworkSpec() {
      return this.networkSpec;
   }

   public void setNetworkSpec(VchaClusterNetworkSpec var1) {
      this.networkSpec = var1;
   }
}
