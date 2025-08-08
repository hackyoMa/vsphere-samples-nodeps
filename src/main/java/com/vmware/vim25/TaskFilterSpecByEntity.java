package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TaskFilterSpecByEntity",
   propOrder = {"entity", "recursion"}
)
public class TaskFilterSpecByEntity extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   @XmlElement(
      required = true
   )
   protected TaskFilterSpecRecursionOption recursion;

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public TaskFilterSpecRecursionOption getRecursion() {
      return this.recursion;
   }

   public void setRecursion(TaskFilterSpecRecursionOption var1) {
      this.recursion = var1;
   }
}
