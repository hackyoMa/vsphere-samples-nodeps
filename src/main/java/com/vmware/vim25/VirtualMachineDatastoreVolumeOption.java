package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineDatastoreVolumeOption",
   propOrder = {"fileSystemType", "majorVersion"}
)
public class VirtualMachineDatastoreVolumeOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String fileSystemType;
   protected Integer majorVersion;

   public String getFileSystemType() {
      return this.fileSystemType;
   }

   public void setFileSystemType(String var1) {
      this.fileSystemType = var1;
   }

   public Integer getMajorVersion() {
      return this.majorVersion;
   }

   public void setMajorVersion(Integer var1) {
      this.majorVersion = var1;
   }
}
