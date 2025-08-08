package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateVirtualSwitchRequestType",
   propOrder = {"_this", "vswitchName", "spec"}
)
public class UpdateVirtualSwitchRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String vswitchName;
   @XmlElement(
      required = true
   )
   protected HostVirtualSwitchSpec spec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getVswitchName() {
      return this.vswitchName;
   }

   public void setVswitchName(String var1) {
      this.vswitchName = var1;
   }

   public HostVirtualSwitchSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostVirtualSwitchSpec var1) {
      this.spec = var1;
   }
}
