package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestOsDescriptor",
   propOrder = {"id", "family", "fullName", "supportedMaxCPUs", "numSupportedPhysicalSockets", "numSupportedCoresPerSocket", "supportedMinMemMB", "supportedMaxMemMB", "recommendedMemMB", "recommendedColorDepth", "supportedDiskControllerList", "recommendedSCSIController", "recommendedDiskController", "supportedNumDisks", "recommendedDiskSizeMB", "recommendedCdromController", "supportedEthernetCard", "recommendedEthernetCard", "supportsSlaveDisk", "cpuFeatureMask", "smcRequired", "supportsWakeOnLan", "supportsVMI", "supportsMemoryHotAdd", "supportsCpuHotAdd", "supportsCpuHotRemove", "supportedFirmware", "recommendedFirmware", "supportedUSBControllerList", "recommendedUSBController", "supports3D", "recommended3D", "smcRecommended", "ich7MRecommended", "usbRecommended", "supportLevel", "supportedForCreate", "vramSizeInKB", "numSupportedFloppyDevices", "wakeOnLanEthernetCard", "supportsPvscsiControllerForBoot", "diskUuidEnabled", "supportsHotPlugPCI", "supportsSecureBoot", "defaultSecureBoot", "persistentMemorySupported", "supportedMinPersistentMemoryMB", "supportedMaxPersistentMemoryMB", "recommendedPersistentMemoryMB", "persistentMemoryHotAddSupported", "persistentMemoryHotRemoveSupported", "persistentMemoryColdGrowthSupported", "persistentMemoryColdGrowthGranularityMB", "persistentMemoryHotGrowthSupported", "persistentMemoryHotGrowthGranularityMB", "numRecommendedPhysicalSockets", "numRecommendedCoresPerSocket", "vvtdSupported", "vbsSupported", "supportsTPM20"}
)
public class GuestOsDescriptor extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String id;
   @XmlElement(
      required = true
   )
   protected String family;
   @XmlElement(
      required = true
   )
   protected String fullName;
   protected int supportedMaxCPUs;
   protected Integer numSupportedPhysicalSockets;
   protected Integer numSupportedCoresPerSocket;
   protected int supportedMinMemMB;
   protected int supportedMaxMemMB;
   protected int recommendedMemMB;
   protected int recommendedColorDepth;
   @XmlElement(
      required = true
   )
   protected List<String> supportedDiskControllerList;
   protected String recommendedSCSIController;
   @XmlElement(
      required = true
   )
   protected String recommendedDiskController;
   protected int supportedNumDisks;
   protected int recommendedDiskSizeMB;
   protected String recommendedCdromController;
   @XmlElement(
      required = true
   )
   protected List<String> supportedEthernetCard;
   protected String recommendedEthernetCard;
   protected Boolean supportsSlaveDisk;
   protected List<HostCpuIdInfo> cpuFeatureMask;
   protected Boolean smcRequired;
   protected boolean supportsWakeOnLan;
   protected Boolean supportsVMI;
   protected Boolean supportsMemoryHotAdd;
   protected Boolean supportsCpuHotAdd;
   protected Boolean supportsCpuHotRemove;
   protected List<String> supportedFirmware;
   protected String recommendedFirmware;
   protected List<String> supportedUSBControllerList;
   protected String recommendedUSBController;
   protected Boolean supports3D;
   protected Boolean recommended3D;
   protected Boolean smcRecommended;
   @XmlElement(
      name = "ich7mRecommended"
   )
   protected Boolean ich7MRecommended;
   protected Boolean usbRecommended;
   protected String supportLevel;
   protected Boolean supportedForCreate;
   @XmlElement(
      name = "vRAMSizeInKB"
   )
   protected IntOption vramSizeInKB;
   protected Integer numSupportedFloppyDevices;
   protected List<String> wakeOnLanEthernetCard;
   protected Boolean supportsPvscsiControllerForBoot;
   protected Boolean diskUuidEnabled;
   protected Boolean supportsHotPlugPCI;
   protected Boolean supportsSecureBoot;
   protected Boolean defaultSecureBoot;
   protected Boolean persistentMemorySupported;
   protected Long supportedMinPersistentMemoryMB;
   protected Long supportedMaxPersistentMemoryMB;
   protected Long recommendedPersistentMemoryMB;
   protected Boolean persistentMemoryHotAddSupported;
   protected Boolean persistentMemoryHotRemoveSupported;
   protected Boolean persistentMemoryColdGrowthSupported;
   protected Long persistentMemoryColdGrowthGranularityMB;
   protected Boolean persistentMemoryHotGrowthSupported;
   protected Long persistentMemoryHotGrowthGranularityMB;
   protected Integer numRecommendedPhysicalSockets;
   protected Integer numRecommendedCoresPerSocket;
   protected BoolOption vvtdSupported;
   protected BoolOption vbsSupported;
   protected Boolean supportsTPM20;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getFamily() {
      return this.family;
   }

   public void setFamily(String var1) {
      this.family = var1;
   }

   public String getFullName() {
      return this.fullName;
   }

   public void setFullName(String var1) {
      this.fullName = var1;
   }

   public int getSupportedMaxCPUs() {
      return this.supportedMaxCPUs;
   }

   public void setSupportedMaxCPUs(int var1) {
      this.supportedMaxCPUs = var1;
   }

   public Integer getNumSupportedPhysicalSockets() {
      return this.numSupportedPhysicalSockets;
   }

   public void setNumSupportedPhysicalSockets(Integer var1) {
      this.numSupportedPhysicalSockets = var1;
   }

   public Integer getNumSupportedCoresPerSocket() {
      return this.numSupportedCoresPerSocket;
   }

   public void setNumSupportedCoresPerSocket(Integer var1) {
      this.numSupportedCoresPerSocket = var1;
   }

   public int getSupportedMinMemMB() {
      return this.supportedMinMemMB;
   }

   public void setSupportedMinMemMB(int var1) {
      this.supportedMinMemMB = var1;
   }

   public int getSupportedMaxMemMB() {
      return this.supportedMaxMemMB;
   }

   public void setSupportedMaxMemMB(int var1) {
      this.supportedMaxMemMB = var1;
   }

   public int getRecommendedMemMB() {
      return this.recommendedMemMB;
   }

   public void setRecommendedMemMB(int var1) {
      this.recommendedMemMB = var1;
   }

   public int getRecommendedColorDepth() {
      return this.recommendedColorDepth;
   }

   public void setRecommendedColorDepth(int var1) {
      this.recommendedColorDepth = var1;
   }

   public List<String> getSupportedDiskControllerList() {
      if (this.supportedDiskControllerList == null) {
         this.supportedDiskControllerList = new ArrayList();
      }

      return this.supportedDiskControllerList;
   }

   public String getRecommendedSCSIController() {
      return this.recommendedSCSIController;
   }

   public void setRecommendedSCSIController(String var1) {
      this.recommendedSCSIController = var1;
   }

   public String getRecommendedDiskController() {
      return this.recommendedDiskController;
   }

   public void setRecommendedDiskController(String var1) {
      this.recommendedDiskController = var1;
   }

   public int getSupportedNumDisks() {
      return this.supportedNumDisks;
   }

   public void setSupportedNumDisks(int var1) {
      this.supportedNumDisks = var1;
   }

   public int getRecommendedDiskSizeMB() {
      return this.recommendedDiskSizeMB;
   }

   public void setRecommendedDiskSizeMB(int var1) {
      this.recommendedDiskSizeMB = var1;
   }

   public String getRecommendedCdromController() {
      return this.recommendedCdromController;
   }

   public void setRecommendedCdromController(String var1) {
      this.recommendedCdromController = var1;
   }

   public List<String> getSupportedEthernetCard() {
      if (this.supportedEthernetCard == null) {
         this.supportedEthernetCard = new ArrayList();
      }

      return this.supportedEthernetCard;
   }

   public String getRecommendedEthernetCard() {
      return this.recommendedEthernetCard;
   }

   public void setRecommendedEthernetCard(String var1) {
      this.recommendedEthernetCard = var1;
   }

   public Boolean isSupportsSlaveDisk() {
      return this.supportsSlaveDisk;
   }

   public void setSupportsSlaveDisk(Boolean var1) {
      this.supportsSlaveDisk = var1;
   }

   public List<HostCpuIdInfo> getCpuFeatureMask() {
      if (this.cpuFeatureMask == null) {
         this.cpuFeatureMask = new ArrayList();
      }

      return this.cpuFeatureMask;
   }

   public Boolean isSmcRequired() {
      return this.smcRequired;
   }

   public void setSmcRequired(Boolean var1) {
      this.smcRequired = var1;
   }

   public boolean isSupportsWakeOnLan() {
      return this.supportsWakeOnLan;
   }

   public void setSupportsWakeOnLan(boolean var1) {
      this.supportsWakeOnLan = var1;
   }

   public Boolean isSupportsVMI() {
      return this.supportsVMI;
   }

   public void setSupportsVMI(Boolean var1) {
      this.supportsVMI = var1;
   }

   public Boolean isSupportsMemoryHotAdd() {
      return this.supportsMemoryHotAdd;
   }

   public void setSupportsMemoryHotAdd(Boolean var1) {
      this.supportsMemoryHotAdd = var1;
   }

   public Boolean isSupportsCpuHotAdd() {
      return this.supportsCpuHotAdd;
   }

   public void setSupportsCpuHotAdd(Boolean var1) {
      this.supportsCpuHotAdd = var1;
   }

   public Boolean isSupportsCpuHotRemove() {
      return this.supportsCpuHotRemove;
   }

   public void setSupportsCpuHotRemove(Boolean var1) {
      this.supportsCpuHotRemove = var1;
   }

   public List<String> getSupportedFirmware() {
      if (this.supportedFirmware == null) {
         this.supportedFirmware = new ArrayList();
      }

      return this.supportedFirmware;
   }

   public String getRecommendedFirmware() {
      return this.recommendedFirmware;
   }

   public void setRecommendedFirmware(String var1) {
      this.recommendedFirmware = var1;
   }

   public List<String> getSupportedUSBControllerList() {
      if (this.supportedUSBControllerList == null) {
         this.supportedUSBControllerList = new ArrayList();
      }

      return this.supportedUSBControllerList;
   }

   public String getRecommendedUSBController() {
      return this.recommendedUSBController;
   }

   public void setRecommendedUSBController(String var1) {
      this.recommendedUSBController = var1;
   }

   public Boolean isSupports3D() {
      return this.supports3D;
   }

   public void setSupports3D(Boolean var1) {
      this.supports3D = var1;
   }

   public Boolean isRecommended3D() {
      return this.recommended3D;
   }

   public void setRecommended3D(Boolean var1) {
      this.recommended3D = var1;
   }

   public Boolean isSmcRecommended() {
      return this.smcRecommended;
   }

   public void setSmcRecommended(Boolean var1) {
      this.smcRecommended = var1;
   }

   public Boolean isIch7MRecommended() {
      return this.ich7MRecommended;
   }

   public void setIch7MRecommended(Boolean var1) {
      this.ich7MRecommended = var1;
   }

   public Boolean isUsbRecommended() {
      return this.usbRecommended;
   }

   public void setUsbRecommended(Boolean var1) {
      this.usbRecommended = var1;
   }

   public String getSupportLevel() {
      return this.supportLevel;
   }

   public void setSupportLevel(String var1) {
      this.supportLevel = var1;
   }

   public Boolean isSupportedForCreate() {
      return this.supportedForCreate;
   }

   public void setSupportedForCreate(Boolean var1) {
      this.supportedForCreate = var1;
   }

   public IntOption getVRAMSizeInKB() {
      return this.vramSizeInKB;
   }

   public void setVRAMSizeInKB(IntOption var1) {
      this.vramSizeInKB = var1;
   }

   public Integer getNumSupportedFloppyDevices() {
      return this.numSupportedFloppyDevices;
   }

   public void setNumSupportedFloppyDevices(Integer var1) {
      this.numSupportedFloppyDevices = var1;
   }

   public List<String> getWakeOnLanEthernetCard() {
      if (this.wakeOnLanEthernetCard == null) {
         this.wakeOnLanEthernetCard = new ArrayList();
      }

      return this.wakeOnLanEthernetCard;
   }

   public Boolean isSupportsPvscsiControllerForBoot() {
      return this.supportsPvscsiControllerForBoot;
   }

   public void setSupportsPvscsiControllerForBoot(Boolean var1) {
      this.supportsPvscsiControllerForBoot = var1;
   }

   public Boolean isDiskUuidEnabled() {
      return this.diskUuidEnabled;
   }

   public void setDiskUuidEnabled(Boolean var1) {
      this.diskUuidEnabled = var1;
   }

   public Boolean isSupportsHotPlugPCI() {
      return this.supportsHotPlugPCI;
   }

   public void setSupportsHotPlugPCI(Boolean var1) {
      this.supportsHotPlugPCI = var1;
   }

   public Boolean isSupportsSecureBoot() {
      return this.supportsSecureBoot;
   }

   public void setSupportsSecureBoot(Boolean var1) {
      this.supportsSecureBoot = var1;
   }

   public Boolean isDefaultSecureBoot() {
      return this.defaultSecureBoot;
   }

   public void setDefaultSecureBoot(Boolean var1) {
      this.defaultSecureBoot = var1;
   }

   public Boolean isPersistentMemorySupported() {
      return this.persistentMemorySupported;
   }

   public void setPersistentMemorySupported(Boolean var1) {
      this.persistentMemorySupported = var1;
   }

   public Long getSupportedMinPersistentMemoryMB() {
      return this.supportedMinPersistentMemoryMB;
   }

   public void setSupportedMinPersistentMemoryMB(Long var1) {
      this.supportedMinPersistentMemoryMB = var1;
   }

   public Long getSupportedMaxPersistentMemoryMB() {
      return this.supportedMaxPersistentMemoryMB;
   }

   public void setSupportedMaxPersistentMemoryMB(Long var1) {
      this.supportedMaxPersistentMemoryMB = var1;
   }

   public Long getRecommendedPersistentMemoryMB() {
      return this.recommendedPersistentMemoryMB;
   }

   public void setRecommendedPersistentMemoryMB(Long var1) {
      this.recommendedPersistentMemoryMB = var1;
   }

   public Boolean isPersistentMemoryHotAddSupported() {
      return this.persistentMemoryHotAddSupported;
   }

   public void setPersistentMemoryHotAddSupported(Boolean var1) {
      this.persistentMemoryHotAddSupported = var1;
   }

   public Boolean isPersistentMemoryHotRemoveSupported() {
      return this.persistentMemoryHotRemoveSupported;
   }

   public void setPersistentMemoryHotRemoveSupported(Boolean var1) {
      this.persistentMemoryHotRemoveSupported = var1;
   }

   public Boolean isPersistentMemoryColdGrowthSupported() {
      return this.persistentMemoryColdGrowthSupported;
   }

   public void setPersistentMemoryColdGrowthSupported(Boolean var1) {
      this.persistentMemoryColdGrowthSupported = var1;
   }

   public Long getPersistentMemoryColdGrowthGranularityMB() {
      return this.persistentMemoryColdGrowthGranularityMB;
   }

   public void setPersistentMemoryColdGrowthGranularityMB(Long var1) {
      this.persistentMemoryColdGrowthGranularityMB = var1;
   }

   public Boolean isPersistentMemoryHotGrowthSupported() {
      return this.persistentMemoryHotGrowthSupported;
   }

   public void setPersistentMemoryHotGrowthSupported(Boolean var1) {
      this.persistentMemoryHotGrowthSupported = var1;
   }

   public Long getPersistentMemoryHotGrowthGranularityMB() {
      return this.persistentMemoryHotGrowthGranularityMB;
   }

   public void setPersistentMemoryHotGrowthGranularityMB(Long var1) {
      this.persistentMemoryHotGrowthGranularityMB = var1;
   }

   public Integer getNumRecommendedPhysicalSockets() {
      return this.numRecommendedPhysicalSockets;
   }

   public void setNumRecommendedPhysicalSockets(Integer var1) {
      this.numRecommendedPhysicalSockets = var1;
   }

   public Integer getNumRecommendedCoresPerSocket() {
      return this.numRecommendedCoresPerSocket;
   }

   public void setNumRecommendedCoresPerSocket(Integer var1) {
      this.numRecommendedCoresPerSocket = var1;
   }

   public BoolOption getVvtdSupported() {
      return this.vvtdSupported;
   }

   public void setVvtdSupported(BoolOption var1) {
      this.vvtdSupported = var1;
   }

   public BoolOption getVbsSupported() {
      return this.vbsSupported;
   }

   public void setVbsSupported(BoolOption var1) {
      this.vbsSupported = var1;
   }

   public Boolean isSupportsTPM20() {
      return this.supportsTPM20;
   }

   public void setSupportsTPM20(Boolean var1) {
      this.supportsTPM20 = var1;
   }
}
