package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LocalDatastoreCreatedEvent",
   propOrder = {"datastore", "datastoreUrl"}
)
public class LocalDatastoreCreatedEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected DatastoreEventArgument datastore;
   protected String datastoreUrl;

   public DatastoreEventArgument getDatastore() {
      return this.datastore;
   }

   public void setDatastore(DatastoreEventArgument var1) {
      this.datastore = var1;
   }

   public String getDatastoreUrl() {
      return this.datastoreUrl;
   }

   public void setDatastoreUrl(String var1) {
      this.datastoreUrl = var1;
   }
}
