package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EntityEventArgument",
   propOrder = {"name"}
)
@XmlSeeAlso({VmEventArgument.class, ComputeResourceEventArgument.class, ManagedEntityEventArgument.class, AlarmEventArgument.class, ResourcePoolEventArgument.class, DatastoreEventArgument.class, HostEventArgument.class, DatacenterEventArgument.class, FolderEventArgument.class, DvsEventArgument.class, ScheduledTaskEventArgument.class, NetworkEventArgument.class})
public class EntityEventArgument extends EventArgument {
   @XmlElement(
      required = true
   )
   protected String name;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }
}
