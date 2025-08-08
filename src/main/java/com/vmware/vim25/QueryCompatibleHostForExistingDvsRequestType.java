package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryCompatibleHostForExistingDvsRequestType",
   propOrder = {"_this", "container", "recursive", "dvs"}
)
public class QueryCompatibleHostForExistingDvsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference container;
   protected boolean recursive;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference dvs;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getContainer() {
      return this.container;
   }

   public void setContainer(ManagedObjectReference var1) {
      this.container = var1;
   }

   public boolean isRecursive() {
      return this.recursive;
   }

   public void setRecursive(boolean var1) {
      this.recursive = var1;
   }

   public ManagedObjectReference getDvs() {
      return this.dvs;
   }

   public void setDvs(ManagedObjectReference var1) {
      this.dvs = var1;
   }
}
