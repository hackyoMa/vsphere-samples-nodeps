package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ScanHostPatchRequestType",
   propOrder = {"_this", "repository", "updateID"}
)
public class ScanHostPatchRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostPatchManagerLocator repository;
   protected List<String> updateID;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostPatchManagerLocator getRepository() {
      return this.repository;
   }

   public void setRepository(HostPatchManagerLocator var1) {
      this.repository = var1;
   }

   public List<String> getUpdateID() {
      if (this.updateID == null) {
         this.updateID = new ArrayList();
      }

      return this.updateID;
   }
}
