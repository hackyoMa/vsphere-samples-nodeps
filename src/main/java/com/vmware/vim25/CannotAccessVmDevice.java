package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CannotAccessVmDevice",
   propOrder = {"device", "backing", "connected"}
)
@XmlSeeAlso({CannotAccessNetwork.class, CannotAccessVmDisk.class})
public class CannotAccessVmDevice extends CannotAccessVmComponent {
   @XmlElement(
      required = true
   )
   protected String device;
   @XmlElement(
      required = true
   )
   protected String backing;
   protected boolean connected;

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public String getBacking() {
      return this.backing;
   }

   public void setBacking(String var1) {
      this.backing = var1;
   }

   public boolean isConnected() {
      return this.connected;
   }

   public void setConnected(boolean var1) {
      this.connected = var1;
   }
}
