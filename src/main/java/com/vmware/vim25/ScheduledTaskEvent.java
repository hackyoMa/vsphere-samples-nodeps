package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ScheduledTaskEvent",
   propOrder = {"scheduledTask", "entity"}
)
@XmlSeeAlso({ScheduledTaskReconfiguredEvent.class, ScheduledTaskFailedEvent.class, ScheduledTaskRemovedEvent.class, ScheduledTaskEmailCompletedEvent.class, ScheduledTaskStartedEvent.class, ScheduledTaskEmailFailedEvent.class, ScheduledTaskCreatedEvent.class, ScheduledTaskCompletedEvent.class})
public class ScheduledTaskEvent extends Event {
   @XmlElement(
      required = true
   )
   protected ScheduledTaskEventArgument scheduledTask;
   @XmlElement(
      required = true
   )
   protected ManagedEntityEventArgument entity;

   public ScheduledTaskEventArgument getScheduledTask() {
      return this.scheduledTask;
   }

   public void setScheduledTask(ScheduledTaskEventArgument var1) {
      this.scheduledTask = var1;
   }

   public ManagedEntityEventArgument getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedEntityEventArgument var1) {
      this.entity = var1;
   }
}
