package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveVStorageObjSpec",
   propOrder = {"id", "datastore"}
)
public class RetrieveVStorageObjSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ID id;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;

   public ID getId() {
      return this.id;
   }

   public void setId(ID var1) {
      this.id = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }
}
