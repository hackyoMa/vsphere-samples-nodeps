package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AddServiceConsoleVirtualNicRequestType",
   propOrder = {"_this", "portgroup", "nic"}
)
public class AddServiceConsoleVirtualNicRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String portgroup;
   @XmlElement(
      required = true
   )
   protected HostVirtualNicSpec nic;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getPortgroup() {
      return this.portgroup;
   }

   public void setPortgroup(String var1) {
      this.portgroup = var1;
   }

   public HostVirtualNicSpec getNic() {
      return this.nic;
   }

   public void setNic(HostVirtualNicSpec var1) {
      this.nic = var1;
   }
}
