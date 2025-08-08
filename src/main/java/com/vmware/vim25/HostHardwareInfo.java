package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostHardwareInfo",
   propOrder = {"systemInfo", "cpuPowerManagementInfo", "cpuInfo", "cpuPkg", "memorySize", "numaInfo", "smcPresent", "pciDevice", "cpuFeature", "biosInfo", "reliableMemoryInfo", "persistentMemoryInfo"}
)
public class HostHardwareInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostSystemInfo systemInfo;
   protected HostCpuPowerManagementInfo cpuPowerManagementInfo;
   @XmlElement(
      required = true
   )
   protected HostCpuInfo cpuInfo;
   @XmlElement(
      required = true
   )
   protected List<HostCpuPackage> cpuPkg;
   protected long memorySize;
   protected HostNumaInfo numaInfo;
   protected Boolean smcPresent;
   protected List<HostPciDevice> pciDevice;
   protected List<HostCpuIdInfo> cpuFeature;
   protected HostBIOSInfo biosInfo;
   protected HostReliableMemoryInfo reliableMemoryInfo;
   protected HostPersistentMemoryInfo persistentMemoryInfo;

   public HostSystemInfo getSystemInfo() {
      return this.systemInfo;
   }

   public void setSystemInfo(HostSystemInfo var1) {
      this.systemInfo = var1;
   }

   public HostCpuPowerManagementInfo getCpuPowerManagementInfo() {
      return this.cpuPowerManagementInfo;
   }

   public void setCpuPowerManagementInfo(HostCpuPowerManagementInfo var1) {
      this.cpuPowerManagementInfo = var1;
   }

   public HostCpuInfo getCpuInfo() {
      return this.cpuInfo;
   }

   public void setCpuInfo(HostCpuInfo var1) {
      this.cpuInfo = var1;
   }

   public List<HostCpuPackage> getCpuPkg() {
      if (this.cpuPkg == null) {
         this.cpuPkg = new ArrayList();
      }

      return this.cpuPkg;
   }

   public long getMemorySize() {
      return this.memorySize;
   }

   public void setMemorySize(long var1) {
      this.memorySize = var1;
   }

   public HostNumaInfo getNumaInfo() {
      return this.numaInfo;
   }

   public void setNumaInfo(HostNumaInfo var1) {
      this.numaInfo = var1;
   }

   public Boolean isSmcPresent() {
      return this.smcPresent;
   }

   public void setSmcPresent(Boolean var1) {
      this.smcPresent = var1;
   }

   public List<HostPciDevice> getPciDevice() {
      if (this.pciDevice == null) {
         this.pciDevice = new ArrayList();
      }

      return this.pciDevice;
   }

   public List<HostCpuIdInfo> getCpuFeature() {
      if (this.cpuFeature == null) {
         this.cpuFeature = new ArrayList();
      }

      return this.cpuFeature;
   }

   public HostBIOSInfo getBiosInfo() {
      return this.biosInfo;
   }

   public void setBiosInfo(HostBIOSInfo var1) {
      this.biosInfo = var1;
   }

   public HostReliableMemoryInfo getReliableMemoryInfo() {
      return this.reliableMemoryInfo;
   }

   public void setReliableMemoryInfo(HostReliableMemoryInfo var1) {
      this.reliableMemoryInfo = var1;
   }

   public HostPersistentMemoryInfo getPersistentMemoryInfo() {
      return this.persistentMemoryInfo;
   }

   public void setPersistentMemoryInfo(HostPersistentMemoryInfo var1) {
      this.persistentMemoryInfo = var1;
   }
}
