package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDevice",
   propOrder = {"key", "deviceInfo", "backing", "connectable", "slotInfo", "controllerKey", "unitNumber"}
)
@XmlSeeAlso({VirtualDisk.class, VirtualSCSIPassthrough.class, VirtualCdrom.class, VirtualPointingDevice.class, VirtualPCIPassthrough.class, VirtualFloppy.class, VirtualMachineVMIROM.class, VirtualMachineVMCIDevice.class, VirtualUSB.class, VirtualSoundCard.class, VirtualNVDIMM.class, VirtualMachineVideoCard.class, VirtualTPM.class, VirtualKeyboard.class, VirtualEthernetCard.class, VirtualSerialPort.class, VirtualParallelPort.class, VirtualController.class})
public class VirtualDevice extends DynamicData {
   protected int key;
   protected Description deviceInfo;
   protected VirtualDeviceBackingInfo backing;
   protected VirtualDeviceConnectInfo connectable;
   protected VirtualDeviceBusSlotInfo slotInfo;
   protected Integer controllerKey;
   protected Integer unitNumber;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public Description getDeviceInfo() {
      return this.deviceInfo;
   }

   public void setDeviceInfo(Description var1) {
      this.deviceInfo = var1;
   }

   public VirtualDeviceBackingInfo getBacking() {
      return this.backing;
   }

   public void setBacking(VirtualDeviceBackingInfo var1) {
      this.backing = var1;
   }

   public VirtualDeviceConnectInfo getConnectable() {
      return this.connectable;
   }

   public void setConnectable(VirtualDeviceConnectInfo var1) {
      this.connectable = var1;
   }

   public VirtualDeviceBusSlotInfo getSlotInfo() {
      return this.slotInfo;
   }

   public void setSlotInfo(VirtualDeviceBusSlotInfo var1) {
      this.slotInfo = var1;
   }

   public Integer getControllerKey() {
      return this.controllerKey;
   }

   public void setControllerKey(Integer var1) {
      this.controllerKey = var1;
   }

   public Integer getUnitNumber() {
      return this.unitNumber;
   }

   public void setUnitNumber(Integer var1) {
      this.unitNumber = var1;
   }
}
