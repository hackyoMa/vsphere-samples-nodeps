package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TaskReasonAlarm",
   propOrder = {"alarmName", "alarm", "entityName", "entity"}
)
public class TaskReasonAlarm extends TaskReason {
   @XmlElement(
      required = true
   )
   protected String alarmName;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference alarm;
   @XmlElement(
      required = true
   )
   protected String entityName;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;

   public String getAlarmName() {
      return this.alarmName;
   }

   public void setAlarmName(String var1) {
      this.alarmName = var1;
   }

   public ManagedObjectReference getAlarm() {
      return this.alarm;
   }

   public void setAlarm(ManagedObjectReference var1) {
      this.alarm = var1;
   }

   public String getEntityName() {
      return this.entityName;
   }

   public void setEntityName(String var1) {
      this.entityName = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }
}
