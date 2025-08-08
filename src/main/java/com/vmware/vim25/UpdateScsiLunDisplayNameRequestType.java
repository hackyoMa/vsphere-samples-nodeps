package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateScsiLunDisplayNameRequestType",
   propOrder = {"_this", "lunUuid", "displayName"}
)
public class UpdateScsiLunDisplayNameRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String lunUuid;
   @XmlElement(
      required = true
   )
   protected String displayName;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getLunUuid() {
      return this.lunUuid;
   }

   public void setLunUuid(String var1) {
      this.lunUuid = var1;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public void setDisplayName(String var1) {
      this.displayName = var1;
   }
}
