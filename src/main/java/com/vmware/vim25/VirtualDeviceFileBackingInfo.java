package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceFileBackingInfo",
   propOrder = {"fileName", "datastore", "backingObjectId"}
)
@XmlSeeAlso({VirtualParallelPortFileBackingInfo.class, VirtualDiskSparseVer1BackingInfo.class, VirtualNVDIMMBackingInfo.class, VirtualDiskLocalPMemBackingInfo.class, VirtualCdromIsoBackingInfo.class, VirtualFloppyImageBackingInfo.class, VirtualDiskFlatVer1BackingInfo.class, VirtualDiskFlatVer2BackingInfo.class, VirtualDiskRawDiskMappingVer1BackingInfo.class, VirtualDiskSeSparseBackingInfo.class, VirtualDiskSparseVer2BackingInfo.class, VirtualSerialPortFileBackingInfo.class})
public class VirtualDeviceFileBackingInfo extends VirtualDeviceBackingInfo {
   @XmlElement(
      required = true
   )
   protected String fileName;
   protected ManagedObjectReference datastore;
   protected String backingObjectId;

   public String getFileName() {
      return this.fileName;
   }

   public void setFileName(String var1) {
      this.fileName = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public String getBackingObjectId() {
      return this.backingObjectId;
   }

   public void setBackingObjectId(String var1) {
      this.backingObjectId = var1;
   }
}
