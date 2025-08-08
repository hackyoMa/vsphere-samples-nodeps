package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmMigratedEvent",
   propOrder = {"sourceHost", "sourceDatacenter", "sourceDatastore"}
)
@XmlSeeAlso({DrsVmMigratedEvent.class})
public class VmMigratedEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected HostEventArgument sourceHost;
   protected DatacenterEventArgument sourceDatacenter;
   protected DatastoreEventArgument sourceDatastore;

   public HostEventArgument getSourceHost() {
      return this.sourceHost;
   }

   public void setSourceHost(HostEventArgument var1) {
      this.sourceHost = var1;
   }

   public DatacenterEventArgument getSourceDatacenter() {
      return this.sourceDatacenter;
   }

   public void setSourceDatacenter(DatacenterEventArgument var1) {
      this.sourceDatacenter = var1;
   }

   public DatastoreEventArgument getSourceDatastore() {
      return this.sourceDatastore;
   }

   public void setSourceDatastore(DatastoreEventArgument var1) {
      this.sourceDatastore = var1;
   }
}
