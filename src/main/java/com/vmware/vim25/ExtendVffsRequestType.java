package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExtendVffsRequestType",
   propOrder = {"_this", "vffsPath", "devicePath", "spec"}
)
public class ExtendVffsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String vffsPath;
   @XmlElement(
      required = true
   )
   protected String devicePath;
   protected HostDiskPartitionSpec spec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getVffsPath() {
      return this.vffsPath;
   }

   public void setVffsPath(String var1) {
      this.vffsPath = var1;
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
