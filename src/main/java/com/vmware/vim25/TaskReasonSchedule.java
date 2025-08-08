package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TaskReasonSchedule",
   propOrder = {"name", "scheduledTask"}
)
public class TaskReasonSchedule extends TaskReason {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference scheduledTask;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ManagedObjectReference getScheduledTask() {
      return this.scheduledTask;
   }

   public void setScheduledTask(ManagedObjectReference var1) {
      this.scheduledTask = var1;
   }
}
