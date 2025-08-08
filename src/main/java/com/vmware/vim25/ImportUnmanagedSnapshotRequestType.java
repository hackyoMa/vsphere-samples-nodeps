package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ImportUnmanagedSnapshotRequestType",
   propOrder = {"_this", "vdisk", "datacenter", "vvolId"}
)
public class ImportUnmanagedSnapshotRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String vdisk;
   protected ManagedObjectReference datacenter;
   @XmlElement(
      required = true
   )
   protected String vvolId;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getVdisk() {
      return this.vdisk;
   }

   public void setVdisk(String var1) {
      this.vdisk = var1;
   }

   public ManagedObjectReference getDatacenter() {
      return this.datacenter;
   }

   public void setDatacenter(ManagedObjectReference var1) {
      this.datacenter = var1;
   }

   public String getVvolId() {
      return this.vvolId;
   }

   public void setVvolId(String var1) {
      this.vvolId = var1;
   }
}
