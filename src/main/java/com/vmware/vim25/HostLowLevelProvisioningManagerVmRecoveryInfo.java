package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLowLevelProvisioningManagerVmRecoveryInfo",
   propOrder = {"version", "biosUUID", "instanceUUID", "ftInfo"}
)
public class HostLowLevelProvisioningManagerVmRecoveryInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String version;
   @XmlElement(
      required = true
   )
   protected String biosUUID;
   @XmlElement(
      required = true
   )
   protected String instanceUUID;
   protected FaultToleranceConfigInfo ftInfo;

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public String getBiosUUID() {
      return this.biosUUID;
   }

   public void setBiosUUID(String var1) {
      this.biosUUID = var1;
   }

   public String getInstanceUUID() {
      return this.instanceUUID;
   }

   public void setInstanceUUID(String var1) {
      this.instanceUUID = var1;
   }

   public FaultToleranceConfigInfo getFtInfo() {
      return this.ftInfo;
   }

   public void setFtInfo(FaultToleranceConfigInfo var1) {
      this.ftInfo = var1;
   }
}
