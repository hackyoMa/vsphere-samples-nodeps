package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLowLevelProvisioningManagerFileReserveSpec",
   propOrder = {"baseName", "parentDir", "fileType", "storageProfile"}
)
public class HostLowLevelProvisioningManagerFileReserveSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String baseName;
   @XmlElement(
      required = true
   )
   protected String parentDir;
   @XmlElement(
      required = true
   )
   protected String fileType;
   @XmlElement(
      required = true
   )
   protected String storageProfile;

   public String getBaseName() {
      return this.baseName;
   }

   public void setBaseName(String var1) {
      this.baseName = var1;
   }

   public String getParentDir() {
      return this.parentDir;
   }

   public void setParentDir(String var1) {
      this.parentDir = var1;
   }

   public String getFileType() {
      return this.fileType;
   }

   public void setFileType(String var1) {
      this.fileType = var1;
   }

   public String getStorageProfile() {
      return this.storageProfile;
   }

   public void setStorageProfile(String var1) {
      this.storageProfile = var1;
   }
}
