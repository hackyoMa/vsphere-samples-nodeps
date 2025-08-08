package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReconfigureServiceConsoleReservationRequestType",
   propOrder = {"_this", "cfgBytes"}
)
public class ReconfigureServiceConsoleReservationRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected long cfgBytes;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public long getCfgBytes() {
      return this.cfgBytes;
   }

   public void setCfgBytes(long var1) {
      this.cfgBytes = var1;
   }
}
