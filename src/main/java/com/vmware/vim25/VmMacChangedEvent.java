package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmMacChangedEvent",
   propOrder = {"adapter", "oldMac", "newMac"}
)
public class VmMacChangedEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected String adapter;
   @XmlElement(
      required = true
   )
   protected String oldMac;
   @XmlElement(
      required = true
   )
   protected String newMac;

   public String getAdapter() {
      return this.adapter;
   }

   public void setAdapter(String var1) {
      this.adapter = var1;
   }

   public String getOldMac() {
      return this.oldMac;
   }

   public void setOldMac(String var1) {
      this.oldMac = var1;
   }

   public String getNewMac() {
      return this.newMac;
   }

   public void setNewMac(String var1) {
      this.newMac = var1;
   }
}
