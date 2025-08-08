package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmDiskFileQueryFlags",
   propOrder = {"diskType", "capacityKb", "hardwareVersion", "controllerType", "diskExtents", "thin", "encryption"}
)
public class VmDiskFileQueryFlags extends DynamicData {
   protected boolean diskType;
   protected boolean capacityKb;
   protected boolean hardwareVersion;
   protected Boolean controllerType;
   protected Boolean diskExtents;
   protected Boolean thin;
   protected Boolean encryption;

   public boolean isDiskType() {
      return this.diskType;
   }

   public void setDiskType(boolean var1) {
      this.diskType = var1;
   }

   public boolean isCapacityKb() {
      return this.capacityKb;
   }

   public void setCapacityKb(boolean var1) {
      this.capacityKb = var1;
   }

   public boolean isHardwareVersion() {
      return this.hardwareVersion;
   }

   public void setHardwareVersion(boolean var1) {
      this.hardwareVersion = var1;
   }

   public Boolean isControllerType() {
      return this.controllerType;
   }

   public void setControllerType(Boolean var1) {
      this.controllerType = var1;
   }

   public Boolean isDiskExtents() {
      return this.diskExtents;
   }

   public void setDiskExtents(Boolean var1) {
      this.diskExtents = var1;
   }

   public Boolean isThin() {
      return this.thin;
   }

   public void setThin(Boolean var1) {
      this.thin = var1;
   }

   public Boolean isEncryption() {
      return this.encryption;
   }

   public void setEncryption(Boolean var1) {
      this.encryption = var1;
   }
}
