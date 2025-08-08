package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostHostBusAdapter",
   propOrder = {"key", "device", "bus", "status", "model", "driver", "pci"}
)
@XmlSeeAlso({HostParallelScsiHba.class, HostSerialAttachedHba.class, HostBlockHba.class, HostInternetScsiHba.class, HostFibreChannelHba.class})
public class HostHostBusAdapter extends DynamicData {
   protected String key;
   @XmlElement(
      required = true
   )
   protected String device;
   protected int bus;
   @XmlElement(
      required = true
   )
   protected String status;
   @XmlElement(
      required = true
   )
   protected String model;
   protected String driver;
   protected String pci;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public int getBus() {
      return this.bus;
   }

   public void setBus(int var1) {
      this.bus = var1;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }

   public String getModel() {
      return this.model;
   }

   public void setModel(String var1) {
      this.model = var1;
   }

   public String getDriver() {
      return this.driver;
   }

   public void setDriver(String var1) {
      this.driver = var1;
   }

   public String getPci() {
      return this.pci;
   }

   public void setPci(String var1) {
      this.pci = var1;
   }
}
