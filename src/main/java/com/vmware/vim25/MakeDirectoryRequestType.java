package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MakeDirectoryRequestType",
   propOrder = {"_this", "name", "datacenter", "createParentDirectories"}
)
public class MakeDirectoryRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String name;
   protected ManagedObjectReference datacenter;
   protected Boolean createParentDirectories;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ManagedObjectReference getDatacenter() {
      return this.datacenter;
   }

   public void setDatacenter(ManagedObjectReference var1) {
      this.datacenter = var1;
   }

   public Boolean isCreateParentDirectories() {
      return this.createParentDirectories;
   }

   public void setCreateParentDirectories(Boolean var1) {
      this.createParentDirectories = var1;
   }
}
