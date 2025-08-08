package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualHardwareOption",
   propOrder = {"hwVersion", "virtualDeviceOption", "deviceListReadonly", "numCPU", "numCoresPerSocket", "numCpuReadonly", "memoryMB", "numPCIControllers", "numIDEControllers", "numUSBControllers", "numUSBXHCIControllers", "numSIOControllers", "numPS2Controllers", "licensingLimit", "numSupportedWwnPorts", "numSupportedWwnNodes", "resourceConfigOption", "numNVDIMMControllers", "numTPMDevices"}
)
public class VirtualHardwareOption extends DynamicData {
   protected int hwVersion;
   @XmlElement(
      required = true
   )
   protected List<VirtualDeviceOption> virtualDeviceOption;
   protected boolean deviceListReadonly;
   @XmlElement(
      type = Integer.class
   )
   protected List<Integer> numCPU;
   protected IntOption numCoresPerSocket;
   protected boolean numCpuReadonly;
   @XmlElement(
      required = true
   )
   protected LongOption memoryMB;
   @XmlElement(
      required = true
   )
   protected IntOption numPCIControllers;
   @XmlElement(
      required = true
   )
   protected IntOption numIDEControllers;
   @XmlElement(
      required = true
   )
   protected IntOption numUSBControllers;
   protected IntOption numUSBXHCIControllers;
   @XmlElement(
      required = true
   )
   protected IntOption numSIOControllers;
   @XmlElement(
      required = true
   )
   protected IntOption numPS2Controllers;
   protected List<String> licensingLimit;
   protected IntOption numSupportedWwnPorts;
   protected IntOption numSupportedWwnNodes;
   protected ResourceConfigOption resourceConfigOption;
   protected IntOption numNVDIMMControllers;
   protected IntOption numTPMDevices;

   public int getHwVersion() {
      return this.hwVersion;
   }

   public void setHwVersion(int var1) {
      this.hwVersion = var1;
   }

   public List<VirtualDeviceOption> getVirtualDeviceOption() {
      if (this.virtualDeviceOption == null) {
         this.virtualDeviceOption = new ArrayList();
      }

      return this.virtualDeviceOption;
   }

   public boolean isDeviceListReadonly() {
      return this.deviceListReadonly;
   }

   public void setDeviceListReadonly(boolean var1) {
      this.deviceListReadonly = var1;
   }

   public List<Integer> getNumCPU() {
      if (this.numCPU == null) {
         this.numCPU = new ArrayList();
      }

      return this.numCPU;
   }

   public IntOption getNumCoresPerSocket() {
      return this.numCoresPerSocket;
   }

   public void setNumCoresPerSocket(IntOption var1) {
      this.numCoresPerSocket = var1;
   }

   public boolean isNumCpuReadonly() {
      return this.numCpuReadonly;
   }

   public void setNumCpuReadonly(boolean var1) {
      this.numCpuReadonly = var1;
   }

   public LongOption getMemoryMB() {
      return this.memoryMB;
   }

   public void setMemoryMB(LongOption var1) {
      this.memoryMB = var1;
   }

   public IntOption getNumPCIControllers() {
      return this.numPCIControllers;
   }

   public void setNumPCIControllers(IntOption var1) {
      this.numPCIControllers = var1;
   }

   public IntOption getNumIDEControllers() {
      return this.numIDEControllers;
   }

   public void setNumIDEControllers(IntOption var1) {
      this.numIDEControllers = var1;
   }

   public IntOption getNumUSBControllers() {
      return this.numUSBControllers;
   }

   public void setNumUSBControllers(IntOption var1) {
      this.numUSBControllers = var1;
   }

   public IntOption getNumUSBXHCIControllers() {
      return this.numUSBXHCIControllers;
   }

   public void setNumUSBXHCIControllers(IntOption var1) {
      this.numUSBXHCIControllers = var1;
   }

   public IntOption getNumSIOControllers() {
      return this.numSIOControllers;
   }

   public void setNumSIOControllers(IntOption var1) {
      this.numSIOControllers = var1;
   }

   public IntOption getNumPS2Controllers() {
      return this.numPS2Controllers;
   }

   public void setNumPS2Controllers(IntOption var1) {
      this.numPS2Controllers = var1;
   }

   public List<String> getLicensingLimit() {
      if (this.licensingLimit == null) {
         this.licensingLimit = new ArrayList();
      }

      return this.licensingLimit;
   }

   public IntOption getNumSupportedWwnPorts() {
      return this.numSupportedWwnPorts;
   }

   public void setNumSupportedWwnPorts(IntOption var1) {
      this.numSupportedWwnPorts = var1;
   }

   public IntOption getNumSupportedWwnNodes() {
      return this.numSupportedWwnNodes;
   }

   public void setNumSupportedWwnNodes(IntOption var1) {
      this.numSupportedWwnNodes = var1;
   }

   public ResourceConfigOption getResourceConfigOption() {
      return this.resourceConfigOption;
   }

   public void setResourceConfigOption(ResourceConfigOption var1) {
      this.resourceConfigOption = var1;
   }

   public IntOption getNumNVDIMMControllers() {
      return this.numNVDIMMControllers;
   }

   public void setNumNVDIMMControllers(IntOption var1) {
      this.numNVDIMMControllers = var1;
   }

   public IntOption getNumTPMDevices() {
      return this.numTPMDevices;
   }

   public void setNumTPMDevices(IntOption var1) {
      this.numTPMDevices = var1;
   }
}
