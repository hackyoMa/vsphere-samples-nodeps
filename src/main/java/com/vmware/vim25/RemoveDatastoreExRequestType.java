package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RemoveDatastoreExRequestType",
   propOrder = {"_this", "datastore"}
)
public class RemoveDatastoreExRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected List<ManagedObjectReference> datastore;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<ManagedObjectReference> getDatastore() {
      if (this.datastore == null) {
         this.datastore = new ArrayList();
      }

      return this.datastore;
   }
}
