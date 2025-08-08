package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLowLevelProvisioningManagerDiskLayoutSpec",
   propOrder = {"controllerType", "busNumber", "unitNumber", "srcFilename", "dstFilename"}
)
public class HostLowLevelProvisioningManagerDiskLayoutSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String controllerType;
   protected int busNumber;
   protected int unitNumber;
   @XmlElement(
      required = true
   )
   protected String srcFilename;
   @XmlElement(
      required = true
   )
   protected String dstFilename;

   public String getControllerType() {
      return this.controllerType;
   }

   public void setControllerType(String var1) {
      this.controllerType = var1;
   }

   public int getBusNumber() {
      return this.busNumber;
   }

   public void setBusNumber(int var1) {
      this.busNumber = var1;
   }

   public int getUnitNumber() {
      return this.unitNumber;
   }

   public void setUnitNumber(int var1) {
      this.unitNumber = var1;
   }

   public String getSrcFilename() {
      return this.srcFilename;
   }

   public void setSrcFilename(String var1) {
      this.srcFilename = var1;
   }

   public String getDstFilename() {
      return this.dstFilename;
   }

   public void setDstFilename(String var1) {
      this.dstFilename = var1;
   }
}
