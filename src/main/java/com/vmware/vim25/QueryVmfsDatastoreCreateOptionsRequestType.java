package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryVmfsDatastoreCreateOptionsRequestType",
   propOrder = {"_this", "devicePath", "vmfsMajorVersion"}
)
public class QueryVmfsDatastoreCreateOptionsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String devicePath;
   protected Integer vmfsMajorVersion;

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

   public Integer getVmfsMajorVersion() {
      return this.vmfsMajorVersion;
   }

   public void setVmfsMajorVersion(Integer var1) {
      this.vmfsMajorVersion = var1;
   }
}
