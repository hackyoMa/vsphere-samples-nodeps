package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComputeDiskPartitionInfoRequestType",
   propOrder = {"_this", "devicePath", "layout", "partitionFormat"}
)
public class ComputeDiskPartitionInfoRequestType {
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
   protected HostDiskPartitionLayout layout;
   protected String partitionFormat;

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

   public HostDiskPartitionLayout getLayout() {
      return this.layout;
   }

   public void setLayout(HostDiskPartitionLayout var1) {
      this.layout = var1;
   }

   public String getPartitionFormat() {
      return this.partitionFormat;
   }

   public void setPartitionFormat(String var1) {
      this.partitionFormat = var1;
   }
}
