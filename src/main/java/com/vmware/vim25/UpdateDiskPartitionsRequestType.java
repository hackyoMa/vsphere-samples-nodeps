package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateDiskPartitionsRequestType",
   propOrder = {"_this", "devicePath", "spec"}
)
public class UpdateDiskPartitionsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String devicePath;
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionSpec spec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getDevicePath() {
      return this.devicePath;
   }

   public void setDevicePath(String var1) {
      this.devicePath = var1;
   }

   public HostDiskPartitionSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostDiskPartitionSpec var1) {
      this.spec = var1;
   }
}
