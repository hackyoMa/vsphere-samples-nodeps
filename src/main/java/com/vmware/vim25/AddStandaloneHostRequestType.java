package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AddStandaloneHostRequestType",
   propOrder = {"_this", "spec", "compResSpec", "addConnected", "license"}
)
public class AddStandaloneHostRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostConnectSpec spec;
   protected ComputeResourceConfigSpec compResSpec;
   protected boolean addConnected;
   protected String license;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostConnectSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostConnectSpec var1) {
      this.spec = var1;
   }

   public ComputeResourceConfigSpec getCompResSpec() {
      return this.compResSpec;
   }

   public void setCompResSpec(ComputeResourceConfigSpec var1) {
      this.compResSpec = var1;
   }

   public boolean isAddConnected() {
      return this.addConnected;
   }

   public void setAddConnected(boolean var1) {
      this.addConnected = var1;
   }

   public String getLicense() {
      return this.license;
   }

   public void setLicense(String var1) {
      this.license = var1;
   }
}
