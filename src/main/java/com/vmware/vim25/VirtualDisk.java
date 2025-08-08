package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDisk",
   propOrder = {"capacityInKB", "capacityInBytes", "shares", "storageIOAllocation", "diskObjectId", "vFlashCacheConfigInfo", "iofilter", "vDiskId", "nativeUnmanagedLinkedClone"}
)
public class VirtualDisk extends VirtualDevice {
   protected long capacityInKB;
   protected Long capacityInBytes;
   protected SharesInfo shares;
   protected StorageIOAllocationInfo storageIOAllocation;
   protected String diskObjectId;
   protected VirtualDiskVFlashCacheConfigInfo vFlashCacheConfigInfo;
   protected List<String> iofilter;
   protected ID vDiskId;
   protected Boolean nativeUnmanagedLinkedClone;

   public long getCapacityInKB() {
      return this.capacityInKB;
   }

   public void setCapacityInKB(long var1) {
      this.capacityInKB = var1;
   }

   public Long getCapacityInBytes() {
      return this.capacityInBytes;
   }

   public void setCapacityInBytes(Long var1) {
      this.capacityInBytes = var1;
   }

   public SharesInfo getShares() {
      return this.shares;
   }

   public void setShares(SharesInfo var1) {
      this.shares = var1;
   }

   public StorageIOAllocationInfo getStorageIOAllocation() {
      return this.storageIOAllocation;
   }

   public void setStorageIOAllocation(StorageIOAllocationInfo var1) {
      this.storageIOAllocation = var1;
   }

   public String getDiskObjectId() {
      return this.diskObjectId;
   }

   public void setDiskObjectId(String var1) {
      this.diskObjectId = var1;
   }

   public VirtualDiskVFlashCacheConfigInfo getVFlashCacheConfigInfo() {
      return this.vFlashCacheConfigInfo;
   }

   public void setVFlashCacheConfigInfo(VirtualDiskVFlashCacheConfigInfo var1) {
      this.vFlashCacheConfigInfo = var1;
   }

   public List<String> getIofilter() {
      if (this.iofilter == null) {
         this.iofilter = new ArrayList();
      }

      return this.iofilter;
   }

   public ID getVDiskId() {
      return this.vDiskId;
   }

   public void setVDiskId(ID var1) {
      this.vDiskId = var1;
   }

   public Boolean isNativeUnmanagedLinkedClone() {
      return this.nativeUnmanagedLinkedClone;
   }

   public void setNativeUnmanagedLinkedClone(Boolean var1) {
      this.nativeUnmanagedLinkedClone = var1;
   }
}
