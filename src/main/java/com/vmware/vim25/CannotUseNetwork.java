package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CannotUseNetwork",
   propOrder = {"device", "backing", "connected", "reason", "network"}
)
public class CannotUseNetwork extends VmConfigFault {
   @XmlElement(
      required = true
   )
   protected String device;
   @XmlElement(
      required = true
   )
   protected String backing;
   protected boolean connected;
   @XmlElement(
      required = true
   )
   protected String reason;
   protected ManagedObjectReference network;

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

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }

   public ManagedObjectReference getNetwork() {
      return this.network;
   }

   public void setNetwork(ManagedObjectReference var1) {
      this.network = var1;
   }
}
