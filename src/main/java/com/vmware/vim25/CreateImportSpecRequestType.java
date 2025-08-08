package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateImportSpecRequestType",
   propOrder = {"_this", "ovfDescriptor", "resourcePool", "datastore", "cisp"}
)
public class CreateImportSpecRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String ovfDescriptor;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference resourcePool;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   @XmlElement(
      required = true
   )
   protected OvfCreateImportSpecParams cisp;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getOvfDescriptor() {
      return this.ovfDescriptor;
   }

   public void setOvfDescriptor(String var1) {
      this.ovfDescriptor = var1;
   }

   public ManagedObjectReference getResourcePool() {
      return this.resourcePool;
   }

   public void setResourcePool(ManagedObjectReference var1) {
      this.resourcePool = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public OvfCreateImportSpecParams getCisp() {
      return this.cisp;
   }

   public void setCisp(OvfCreateImportSpecParams var1) {
      this.cisp = var1;
   }
}
