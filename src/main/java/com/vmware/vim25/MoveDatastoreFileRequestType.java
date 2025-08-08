package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MoveDatastoreFileRequestType",
   propOrder = {"_this", "sourceName", "sourceDatacenter", "destinationName", "destinationDatacenter", "force"}
)
public class MoveDatastoreFileRequestType {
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
   protected String destinationName;
   protected ManagedObjectReference destinationDatacenter;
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

   public String getDestinationName() {
      return this.destinationName;
   }

   public void setDestinationName(String var1) {
      this.destinationName = var1;
   }

   public ManagedObjectReference getDestinationDatacenter() {
      return this.destinationDatacenter;
   }

   public void setDestinationDatacenter(ManagedObjectReference var1) {
      this.destinationDatacenter = var1;
   }

   public Boolean isForce() {
      return this.force;
   }

   public void setForce(Boolean var1) {
      this.force = var1;
   }
}
