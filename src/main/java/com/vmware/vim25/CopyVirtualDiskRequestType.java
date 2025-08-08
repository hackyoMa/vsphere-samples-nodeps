package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CopyVirtualDiskRequestType",
   propOrder = {"_this", "sourceName", "sourceDatacenter", "destName", "destDatacenter", "destSpec", "force"}
)
public class CopyVirtualDiskRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String sourceName;
   protected ManagedObjectReference sourceDatacenter;
   @XmlElement(
      required = true
   )
   protected String destName;
   protected ManagedObjectReference destDatacenter;
   protected VirtualDiskSpec destSpec;
   protected Boolean force;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getSourceName() {
      return this.sourceName;
   }

   public void setSourceName(String var1) {
      this.sourceName = var1;
   }

   public ManagedObjectReference getSourceDatacenter() {
      return this.sourceDatacenter;
   }

   public void setSourceDatacenter(ManagedObjectReference var1) {
      this.sourceDatacenter = var1;
   }

   public String getDestName() {
      return this.destName;
   }

   public void setDestName(String var1) {
      this.destName = var1;
   }

   public ManagedObjectReference getDestDatacenter() {
      return this.destDatacenter;
   }

   public void setDestDatacenter(ManagedObjectReference var1) {
      this.destDatacenter = var1;
   }

   public VirtualDiskSpec getDestSpec() {
      return this.destSpec;
   }

   public void setDestSpec(VirtualDiskSpec var1) {
      this.destSpec = var1;
   }

   public Boolean isForce() {
      return this.force;
   }

   public void setForce(Boolean var1) {
      this.force = var1;
   }
}
