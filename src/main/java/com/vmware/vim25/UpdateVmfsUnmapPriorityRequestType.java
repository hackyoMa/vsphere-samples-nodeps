package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateVmfsUnmapPriorityRequestType",
   propOrder = {"_this", "vmfsUuid", "unmapPriority"}
)
public class UpdateVmfsUnmapPriorityRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String vmfsUuid;
   @XmlElement(
      required = true
   )
   protected String unmapPriority;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getVmfsUuid() {
      return this.vmfsUuid;
   }

   public void setVmfsUuid(String var1) {
      this.vmfsUuid = var1;
   }

   public String getUnmapPriority() {
      return this.unmapPriority;
   }

   public void setUnmapPriority(String var1) {
      this.unmapPriority = var1;
   }
}
