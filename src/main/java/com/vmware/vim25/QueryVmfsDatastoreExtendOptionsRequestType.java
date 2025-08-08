package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryVmfsDatastoreExtendOptionsRequestType",
   propOrder = {"_this", "datastore", "devicePath", "suppressExpandCandidates"}
)
public class QueryVmfsDatastoreExtendOptionsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   @XmlElement(
      required = true
   )
   protected String devicePath;
   protected Boolean suppressExpandCandidates;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public String getDevicePath() {
      return this.devicePath;
   }

   public void setDevicePath(String var1) {
      this.devicePath = var1;
   }

   public Boolean isSuppressExpandCandidates() {
      return this.suppressExpandCandidates;
   }

   public void setSuppressExpandCandidates(Boolean var1) {
      this.suppressExpandCandidates = var1;
   }
}
