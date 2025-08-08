package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DeleteScsiLunStateRequestType",
   propOrder = {"_this", "lunCanonicalName"}
)
public class DeleteScsiLunStateRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String lunCanonicalName;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getLunCanonicalName() {
      return this.lunCanonicalName;
   }

   public void setLunCanonicalName(String var1) {
      this.lunCanonicalName = var1;
   }
}
