package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExtendVmfsDatastoreRequestType",
   propOrder = {"_this", "datastore", "spec"}
)
public class ExtendVmfsDatastoreRequestType {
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
   protected VmfsDatastoreExtendSpec spec;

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

   public VmfsDatastoreExtendSpec getSpec() {
      return this.spec;
   }

   public void setSpec(VmfsDatastoreExtendSpec var1) {
      this.spec = var1;
   }
}
