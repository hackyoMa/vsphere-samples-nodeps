package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DeleteVffsVolumeStateRequestType",
   propOrder = {"_this", "vffsUuid"}
)
public class DeleteVffsVolumeStateRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String vffsUuid;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getVffsUuid() {
      return this.vffsUuid;
   }

   public void setVffsUuid(String var1) {
      this.vffsUuid = var1;
   }
}
