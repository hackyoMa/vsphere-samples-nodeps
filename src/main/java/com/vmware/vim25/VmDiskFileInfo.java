package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmDiskFileInfo",
   propOrder = {"diskType", "capacityKb", "hardwareVersion", "controllerType", "diskExtents", "thin", "encryption"}
)
public class VmDiskFileInfo extends FileInfo {
   protected String diskType;
   protected Long capacityKb;
   protected Integer hardwareVersion;
   protected String controllerType;
   protected List<String> diskExtents;
   protected Boolean thin;
   protected VmDiskFileEncryptionInfo encryption;

   public String getDiskType() {
      return this.diskType;
   }

   public void setDiskType(String var1) {
      this.diskType = var1;
   }

   public Long getCapacityKb() {
      return this.capacityKb;
   }

   public void setCapacityKb(Long var1) {
      this.capacityKb = var1;
   }

   public Integer getHardwareVersion() {
      return this.hardwareVersion;
   }

   public void setHardwareVersion(Integer var1) {
      this.hardwareVersion = var1;
   }

   public String getControllerType() {
      return this.controllerType;
   }

   public void setControllerType(String var1) {
      this.controllerType = var1;
   }

   public List<String> getDiskExtents() {
      if (this.diskExtents == null) {
         this.diskExtents = new ArrayList();
      }

      return this.diskExtents;
   }

   public Boolean isThin() {
      return this.thin;
   }

   public void setThin(Boolean var1) {
      this.thin = var1;
   }

   public VmDiskFileEncryptionInfo getEncryption() {
      return this.encryption;
   }

   public void setEncryption(VmDiskFileEncryptionInfo var1) {
      this.encryption = var1;
   }
}
