package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MarkAsNonLocalRequestType",
   propOrder = {"_this", "scsiDiskUuid"}
)
public class MarkAsNonLocalRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String scsiDiskUuid;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getScsiDiskUuid() {
      return this.scsiDiskUuid;
   }

   public void setScsiDiskUuid(String var1) {
      this.scsiDiskUuid = var1;
   }
}
