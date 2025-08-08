package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AttachVmfsExtentRequestType",
   propOrder = {"_this", "vmfsPath", "extent"}
)
public class AttachVmfsExtentRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String vmfsPath;
   @XmlElement(
      required = true
   )
   protected HostScsiDiskPartition extent;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getVmfsPath() {
      return this.vmfsPath;
   }

   public void setVmfsPath(String var1) {
      this.vmfsPath = var1;
   }

   public HostScsiDiskPartition getExtent() {
      return this.extent;
   }

   public void setExtent(HostScsiDiskPartition var1) {
      this.extent = var1;
   }
}
