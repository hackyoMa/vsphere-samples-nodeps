package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LockerReconfiguredEvent",
   propOrder = {"oldDatastore", "newDatastore"}
)
public class LockerReconfiguredEvent extends Event {
   protected DatastoreEventArgument oldDatastore;
   protected DatastoreEventArgument newDatastore;

   public DatastoreEventArgument getOldDatastore() {
      return this.oldDatastore;
   }

   public void setOldDatastore(DatastoreEventArgument var1) {
      this.oldDatastore = var1;
   }

   public DatastoreEventArgument getNewDatastore() {
      return this.newDatastore;
   }

   public void setNewDatastore(DatastoreEventArgument var1) {
      this.newDatastore = var1;
   }
}
