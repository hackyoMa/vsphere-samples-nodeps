package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPciDevice",
   propOrder = {"id", "classId", "bus", "slot", "function", "vendorId", "subVendorId", "vendorName", "deviceId", "subDeviceId", "parentBridge", "deviceName"}
)
public class HostPciDevice extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String id;
   protected short classId;
   protected byte bus;
   protected byte slot;
   protected byte function;
   protected short vendorId;
   protected short subVendorId;
   @XmlElement(
      required = true
   )
   protected String vendorName;
   protected short deviceId;
   protected short subDeviceId;
   protected String parentBridge;
   @XmlElement(
      required = true
   )
   protected String deviceName;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public short getClassId() {
      return this.classId;
   }

   public void setClassId(short var1) {
      this.classId = var1;
   }

   public byte getBus() {
      return this.bus;
   }

   public void setBus(byte var1) {
      this.bus = var1;
   }

   public byte getSlot() {
      return this.slot;
   }

   public void setSlot(byte var1) {
      this.slot = var1;
   }

   public byte getFunction() {
      return this.function;
   }

   public void setFunction(byte var1) {
      this.function = var1;
   }

   public short getVendorId() {
      return this.vendorId;
   }

   public void setVendorId(short var1) {
      this.vendorId = var1;
   }

   public short getSubVendorId() {
      return this.subVendorId;
   }

   public void setSubVendorId(short var1) {
      this.subVendorId = var1;
   }

   public String getVendorName() {
      return this.vendorName;
   }

   public void setVendorName(String var1) {
      this.vendorName = var1;
   }

   public short getDeviceId() {
      return this.deviceId;
   }

   public void setDeviceId(short var1) {
      this.deviceId = var1;
   }

   public short getSubDeviceId() {
      return this.subDeviceId;
   }

   public void setSubDeviceId(short var1) {
      this.subDeviceId = var1;
   }

   public String getParentBridge() {
      return this.parentBridge;
   }

   public void setParentBridge(String var1) {
      this.parentBridge = var1;
   }

   public String getDeviceName() {
      return this.deviceName;
   }

   public void setDeviceName(String var1) {
      this.deviceName = var1;
   }
}
