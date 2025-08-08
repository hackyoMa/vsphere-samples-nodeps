package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ConfigTarget",
   propOrder = {"numCpus", "numCpuCores", "numNumaNodes", "smcPresent", "datastore", "network", "opaqueNetwork", "distributedVirtualPortgroup", "distributedVirtualSwitch", "cdRom", "serial", "parallel", "sound", "usb", "floppy", "legacyNetworkInfo", "scsiPassthrough", "scsiDisk", "ideDisk", "maxMemMBOptimalPerf", "resourcePool", "autoVmotion", "pciPassthrough", "sriov", "vFlashModule", "sharedGpuPassthroughTypes", "availablePersistentMemoryReservationMB"}
)
public class ConfigTarget extends DynamicData {
   protected int numCpus;
   protected int numCpuCores;
   protected int numNumaNodes;
   protected Boolean smcPresent;
   protected List<VirtualMachineDatastoreInfo> datastore;
   protected List<VirtualMachineNetworkInfo> network;
   protected List<OpaqueNetworkTargetInfo> opaqueNetwork;
   protected List<DistributedVirtualPortgroupInfo> distributedVirtualPortgroup;
   protected List<DistributedVirtualSwitchInfo> distributedVirtualSwitch;
   protected List<VirtualMachineCdromInfo> cdRom;
   protected List<VirtualMachineSerialInfo> serial;
   protected List<VirtualMachineParallelInfo> parallel;
   protected List<VirtualMachineSoundInfo> sound;
   protected List<VirtualMachineUsbInfo> usb;
   protected List<VirtualMachineFloppyInfo> floppy;
   protected List<VirtualMachineLegacyNetworkSwitchInfo> legacyNetworkInfo;
   protected List<VirtualMachineScsiPassthroughInfo> scsiPassthrough;
   protected List<VirtualMachineScsiDiskDeviceInfo> scsiDisk;
   protected List<VirtualMachineIdeDiskDeviceInfo> ideDisk;
   protected int maxMemMBOptimalPerf;
   protected ResourcePoolRuntimeInfo resourcePool;
   protected Boolean autoVmotion;
   protected List<VirtualMachinePciPassthroughInfo> pciPassthrough;
   protected List<VirtualMachineSriovInfo> sriov;
   protected List<VirtualMachineVFlashModuleInfo> vFlashModule;
   protected List<VirtualMachinePciSharedGpuPassthroughInfo> sharedGpuPassthroughTypes;
   protected Long availablePersistentMemoryReservationMB;

   public int getNumCpus() {
      return this.numCpus;
   }

   public void setNumCpus(int var1) {
      this.numCpus = var1;
   }

   public int getNumCpuCores() {
      return this.numCpuCores;
   }

   public void setNumCpuCores(int var1) {
      this.numCpuCores = var1;
   }

   public int getNumNumaNodes() {
      return this.numNumaNodes;
   }

   public void setNumNumaNodes(int var1) {
      this.numNumaNodes = var1;
   }

   public Boolean isSmcPresent() {
      return this.smcPresent;
   }

   public void setSmcPresent(Boolean var1) {
      this.smcPresent = var1;
   }

   public List<VirtualMachineDatastoreInfo> getDatastore() {
      if (this.datastore == null) {
         this.datastore = new ArrayList();
      }

      return this.datastore;
   }

   public List<VirtualMachineNetworkInfo> getNetwork() {
      if (this.network == null) {
         this.network = new ArrayList();
      }

      return this.network;
   }

   public List<OpaqueNetworkTargetInfo> getOpaqueNetwork() {
      if (this.opaqueNetwork == null) {
         this.opaqueNetwork = new ArrayList();
      }

      return this.opaqueNetwork;
   }

   public List<DistributedVirtualPortgroupInfo> getDistributedVirtualPortgroup() {
      if (this.distributedVirtualPortgroup == null) {
         this.distributedVirtualPortgroup = new ArrayList();
      }

      return this.distributedVirtualPortgroup;
   }

   public List<DistributedVirtualSwitchInfo> getDistributedVirtualSwitch() {
      if (this.distributedVirtualSwitch == null) {
         this.distributedVirtualSwitch = new ArrayList();
      }

      return this.distributedVirtualSwitch;
   }

   public List<VirtualMachineCdromInfo> getCdRom() {
      if (this.cdRom == null) {
         this.cdRom = new ArrayList();
      }

      return this.cdRom;
   }

   public List<VirtualMachineSerialInfo> getSerial() {
      if (this.serial == null) {
         this.serial = new ArrayList();
      }

      return this.serial;
   }

   public List<VirtualMachineParallelInfo> getParallel() {
      if (this.parallel == null) {
         this.parallel = new ArrayList();
      }

      return this.parallel;
   }

   public List<VirtualMachineSoundInfo> getSound() {
      if (this.sound == null) {
         this.sound = new ArrayList();
      }

      return this.sound;
   }

   public List<VirtualMachineUsbInfo> getUsb() {
      if (this.usb == null) {
         this.usb = new ArrayList();
      }

      return this.usb;
   }

   public List<VirtualMachineFloppyInfo> getFloppy() {
      if (this.floppy == null) {
         this.floppy = new ArrayList();
      }

      return this.floppy;
   }

   public List<VirtualMachineLegacyNetworkSwitchInfo> getLegacyNetworkInfo() {
      if (this.legacyNetworkInfo == null) {
         this.legacyNetworkInfo = new ArrayList();
      }

      return this.legacyNetworkInfo;
   }

   public List<VirtualMachineScsiPassthroughInfo> getScsiPassthrough() {
      if (this.scsiPassthrough == null) {
         this.scsiPassthrough = new ArrayList();
      }

      return this.scsiPassthrough;
   }

   public List<VirtualMachineScsiDiskDeviceInfo> getScsiDisk() {
      if (this.scsiDisk == null) {
         this.scsiDisk = new ArrayList();
      }

      return this.scsiDisk;
   }

   public List<VirtualMachineIdeDiskDeviceInfo> getIdeDisk() {
      if (this.ideDisk == null) {
         this.ideDisk = new ArrayList();
      }

      return this.ideDisk;
   }

   public int getMaxMemMBOptimalPerf() {
      return this.maxMemMBOptimalPerf;
   }

   public void setMaxMemMBOptimalPerf(int var1) {
      this.maxMemMBOptimalPerf = var1;
   }

   public ResourcePoolRuntimeInfo getResourcePool() {
      return this.resourcePool;
   }

   public void setResourcePool(ResourcePoolRuntimeInfo var1) {
      this.resourcePool = var1;
   }

   public Boolean isAutoVmotion() {
      return this.autoVmotion;
   }

   public void setAutoVmotion(Boolean var1) {
      this.autoVmotion = var1;
   }

   public List<VirtualMachinePciPassthroughInfo> getPciPassthrough() {
      if (this.pciPassthrough == null) {
         this.pciPassthrough = new ArrayList();
      }

      return this.pciPassthrough;
   }

   public List<VirtualMachineSriovInfo> getSriov() {
      if (this.sriov == null) {
         this.sriov = new ArrayList();
      }

      return this.sriov;
   }

   public List<VirtualMachineVFlashModuleInfo> getVFlashModule() {
      if (this.vFlashModule == null) {
         this.vFlashModule = new ArrayList();
      }

      return this.vFlashModule;
   }

   public List<VirtualMachinePciSharedGpuPassthroughInfo> getSharedGpuPassthroughTypes() {
      if (this.sharedGpuPassthroughTypes == null) {
         this.sharedGpuPassthroughTypes = new ArrayList();
      }

      return this.sharedGpuPassthroughTypes;
   }

   public Long getAvailablePersistentMemoryReservationMB() {
      return this.availablePersistentMemoryReservationMB;
   }

   public void setAvailablePersistentMemoryReservationMB(Long var1) {
      this.availablePersistentMemoryReservationMB = var1;
   }
}
