package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVffsSpec",
   propOrder = {"devicePath", "partition", "majorVersion", "volumeName"}
)
public class HostVffsSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String devicePath;
   protected HostDiskPartitionSpec partition;
   protected int majorVersion;
   @XmlElement(
      required = true
   )
   protected String volumeName;

   public String getDevicePath() {
      return this.devicePath;
   }

   public void setDevicePath(String var1) {
      this.devicePath = var1;
   }

   public HostDiskPartitionSpec getPartition() {
      return this.partition;
   }

   public void setPartition(HostDiskPartitionSpec var1) {
      this.partition = var1;
   }

   public int getMajorVersion() {
      return this.majorVersion;
   }

   public void setMajorVersion(int var1) {
      this.majorVersion = var1;
   }

   public String getVolumeName() {
      return this.volumeName;
   }

   public void setVolumeName(String var1) {
      this.volumeName = var1;
   }
}
