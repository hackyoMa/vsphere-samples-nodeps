package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TaskInProgress",
   propOrder = {"task"}
)
@XmlSeeAlso({VAppTaskInProgress.class})
public class TaskInProgress extends VimFault {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference task;

   public ManagedObjectReference getTask() {
      return this.task;
   }

   public void setTask(ManagedObjectReference var1) {
      this.task = var1;
   }
}
