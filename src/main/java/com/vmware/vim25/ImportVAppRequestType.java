package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ImportVAppRequestType",
   propOrder = {"_this", "spec", "folder", "host"}
)
public class ImportVAppRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ImportSpec spec;
   protected ManagedObjectReference folder;
   protected ManagedObjectReference host;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ImportSpec getSpec() {
      return this.spec;
   }

   public void setSpec(ImportSpec var1) {
      this.spec = var1;
   }

   public ManagedObjectReference getFolder() {
      return this.folder;
   }

   public void setFolder(ManagedObjectReference var1) {
      this.folder = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }
}
