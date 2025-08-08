package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFileSystemMountInfo",
   propOrder = {"mountInfo", "volume", "vStorageSupport"}
)
public class HostFileSystemMountInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostMountInfo mountInfo;
   @XmlElement(
      required = true
   )
   protected HostFileSystemVolume volume;
   protected String vStorageSupport;

   public HostMountInfo getMountInfo() {
      return this.mountInfo;
   }

   public void setMountInfo(HostMountInfo var1) {
      this.mountInfo = var1;
   }

   public HostFileSystemVolume getVolume() {
      return this.volume;
   }

   public void setVolume(HostFileSystemVolume var1) {
      this.volume = var1;
   }

   public String getVStorageSupport() {
      return this.vStorageSupport;
   }

   public void setVStorageSupport(String var1) {
      this.vStorageSupport = var1;
   }
}
