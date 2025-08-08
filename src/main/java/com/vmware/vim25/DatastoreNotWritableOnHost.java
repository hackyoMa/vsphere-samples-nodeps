package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatastoreNotWritableOnHost",
   propOrder = {"host"}
)
@XmlSeeAlso({SwapDatastoreNotWritableOnHost.class})
public class DatastoreNotWritableOnHost extends InvalidDatastore {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }
}
