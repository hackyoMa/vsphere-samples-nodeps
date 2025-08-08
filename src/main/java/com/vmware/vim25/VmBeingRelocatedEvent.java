package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmBeingRelocatedEvent",
   propOrder = {"destHost", "destDatacenter", "destDatastore"}
)
public class VmBeingRelocatedEvent extends VmRelocateSpecEvent {
   @XmlElement(
      required = true
   )
   protected HostEventArgument destHost;
   protected DatacenterEventArgument destDatacenter;
   protected DatastoreEventArgument destDatastore;

   public HostEventArgument getDestHost() {
      return this.destHost;
   }

   public void setDestHost(HostEventArgument var1) {
      this.destHost = var1;
   }

   public DatacenterEventArgument getDestDatacenter() {
      return this.destDatacenter;
   }

   public void setDestDatacenter(DatacenterEventArgument var1) {
      this.destDatacenter = var1;
   }

   public DatastoreEventArgument getDestDatastore() {
      return this.destDatastore;
   }

   public void setDestDatastore(DatastoreEventArgument var1) {
      this.destDatastore = var1;
   }
}
