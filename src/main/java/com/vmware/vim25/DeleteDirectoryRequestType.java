package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DeleteDirectoryRequestType",
   propOrder = {"_this", "datacenter", "datastorePath"}
)
public class DeleteDirectoryRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference datacenter;
   @XmlElement(
      required = true
   )
   protected String datastorePath;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getDatacenter() {
      return this.datacenter;
   }

   public void setDatacenter(ManagedObjectReference var1) {
      this.datacenter = var1;
   }

   public String getDatastorePath() {
      return this.datastorePath;
   }

   public void setDatastorePath(String var1) {
      this.datastorePath = var1;
   }
}
