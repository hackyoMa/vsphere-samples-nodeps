package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ScheduledTaskEventArgument",
   propOrder = {"scheduledTask"}
)
public class ScheduledTaskEventArgument extends EntityEventArgument {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference scheduledTask;

   public ManagedObjectReference getScheduledTask() {
      return this.scheduledTask;
   }

   public void setScheduledTask(ManagedObjectReference var1) {
      this.scheduledTask = var1;
   }
}
