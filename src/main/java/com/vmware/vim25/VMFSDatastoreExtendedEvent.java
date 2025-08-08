package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMFSDatastoreExtendedEvent",
   propOrder = {"datastore"}
)
public class VMFSDatastoreExtendedEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected DatastoreEventArgument datastore;

   public DatastoreEventArgument getDatastore() {
      return this.datastore;
   }

   public void setDatastore(DatastoreEventArgument var1) {
      this.datastore = var1;
   }
}
