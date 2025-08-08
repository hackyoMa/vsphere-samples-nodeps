package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatastoreEvent",
   propOrder = {"datastore"}
)
@XmlSeeAlso({DatastoreCapacityIncreasedEvent.class, DatastoreRenamedEvent.class, DatastoreIORMReconfiguredEvent.class, NonVIWorkloadDetectedOnDatastoreEvent.class, DatastoreDestroyedEvent.class, DatastoreFileEvent.class, DatastoreDuplicatedEvent.class})
public class DatastoreEvent extends Event {
   protected DatastoreEventArgument datastore;

   public DatastoreEventArgument getDatastore() {
      return this.datastore;
   }

   public void setDatastore(DatastoreEventArgument var1) {
      this.datastore = var1;
   }
}
