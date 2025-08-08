package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateVAppRequestType",
   propOrder = {"_this", "name", "resSpec", "configSpec", "vmFolder"}
)
public class CreateVAppRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected ResourceConfigSpec resSpec;
   @XmlElement(
      required = true
   )
   protected VAppConfigSpec configSpec;
   protected ManagedObjectReference vmFolder;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ResourceConfigSpec getResSpec() {
      return this.resSpec;
   }

   public void setResSpec(ResourceConfigSpec var1) {
      this.resSpec = var1;
   }

   public VAppConfigSpec getConfigSpec() {
      return this.configSpec;
   }

   public void setConfigSpec(VAppConfigSpec var1) {
      this.configSpec = var1;
   }

   public ManagedObjectReference getVmFolder() {
      return this.vmFolder;
   }

   public void setVmFolder(ManagedObjectReference var1) {
      this.vmFolder = var1;
   }
}
