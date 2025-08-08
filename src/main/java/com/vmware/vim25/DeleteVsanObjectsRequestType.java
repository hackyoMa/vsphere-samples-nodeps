package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DeleteVsanObjectsRequestType",
   propOrder = {"_this", "uuids", "force"}
)
public class DeleteVsanObjectsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected List<String> uuids;
   protected Boolean force;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<String> getUuids() {
      if (this.uuids == null) {
         this.uuids = new ArrayList();
      }

      return this.uuids;
   }

   public Boolean isForce() {
      return this.force;
   }

   public void setForce(Boolean var1) {
      this.force = var1;
   }
}
