package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ScheduledTaskInfo",
   propOrder = {"scheduledTask", "entity", "lastModifiedTime", "lastModifiedUser", "nextRunTime", "prevRunTime", "state", "error", "result", "progress", "activeTask", "taskObject"}
)
public class ScheduledTaskInfo extends ScheduledTaskSpec {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference scheduledTask;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastModifiedTime;
   @XmlElement(
      required = true
   )
   protected String lastModifiedUser;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar nextRunTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar prevRunTime;
   @XmlElement(
      required = true
   )
   protected TaskInfoState state;
   protected LocalizedMethodFault error;
   protected Object result;
   protected Integer progress;
   protected ManagedObjectReference activeTask;
   protected ManagedObjectReference taskObject;

   public ManagedObjectReference getScheduledTask() {
      return this.scheduledTask;
   }

   public void setScheduledTask(ManagedObjectReference var1) {
      this.scheduledTask = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public XMLGregorianCalendar getLastModifiedTime() {
      return this.lastModifiedTime;
   }

   public void setLastModifiedTime(XMLGregorianCalendar var1) {
      this.lastModifiedTime = var1;
   }

   public String getLastModifiedUser() {
      return this.lastModifiedUser;
   }

   public void setLastModifiedUser(String var1) {
      this.lastModifiedUser = var1;
   }

   public XMLGregorianCalendar getNextRunTime() {
      return this.nextRunTime;
   }

   public void setNextRunTime(XMLGregorianCalendar var1) {
      this.nextRunTime = var1;
   }

   public XMLGregorianCalendar getPrevRunTime() {
      return this.prevRunTime;
   }

   public void setPrevRunTime(XMLGregorianCalendar var1) {
      this.prevRunTime = var1;
   }

   public TaskInfoState getState() {
      return this.state;
   }

   public void setState(TaskInfoState var1) {
      this.state = var1;
   }

   public LocalizedMethodFault getError() {
      return this.error;
   }

   public void setError(LocalizedMethodFault var1) {
      this.error = var1;
   }

   public Object getResult() {
      return this.result;
   }

   public void setResult(Object var1) {
      this.result = var1;
   }

   public Integer getProgress() {
      return this.progress;
   }

   public void setProgress(Integer var1) {
      this.progress = var1;
   }

   public ManagedObjectReference getActiveTask() {
      return this.activeTask;
   }

   public void setActiveTask(ManagedObjectReference var1) {
      this.activeTask = var1;
   }

   public ManagedObjectReference getTaskObject() {
      return this.taskObject;
   }

   public void setTaskObject(ManagedObjectReference var1) {
      this.taskObject = var1;
   }
}
