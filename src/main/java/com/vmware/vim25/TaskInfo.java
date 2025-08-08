package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TaskInfo",
   propOrder = {"key", "task", "description", "name", "descriptionId", "entity", "entityName", "locked", "state", "cancelled", "cancelable", "error", "result", "progress", "reason", "queueTime", "startTime", "completeTime", "eventChainId", "changeTag", "parentTaskKey", "rootTaskKey", "activationId"}
)
public class TaskInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference task;
   protected LocalizableMessage description;
   protected String name;
   @XmlElement(
      required = true
   )
   protected String descriptionId;
   protected ManagedObjectReference entity;
   protected String entityName;
   protected List<ManagedObjectReference> locked;
   @XmlElement(
      required = true
   )
   protected TaskInfoState state;
   protected boolean cancelled;
   protected boolean cancelable;
   protected LocalizedMethodFault error;
   protected Object result;
   protected Integer progress;
   @XmlElement(
      required = true
   )
   protected TaskReason reason;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar queueTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar startTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar completeTime;
   protected int eventChainId;
   protected String changeTag;
   protected String parentTaskKey;
   protected String rootTaskKey;
   protected String activationId;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public ManagedObjectReference getTask() {
      return this.task;
   }

   public void setTask(ManagedObjectReference var1) {
      this.task = var1;
   }

   public LocalizableMessage getDescription() {
      return this.description;
   }

   public void setDescription(LocalizableMessage var1) {
      this.description = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescriptionId() {
      return this.descriptionId;
   }

   public void setDescriptionId(String var1) {
      this.descriptionId = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public String getEntityName() {
      return this.entityName;
   }

   public void setEntityName(String var1) {
      this.entityName = var1;
   }

   public List<ManagedObjectReference> getLocked() {
      if (this.locked == null) {
         this.locked = new ArrayList();
      }

      return this.locked;
   }

   public TaskInfoState getState() {
      return this.state;
   }

   public void setState(TaskInfoState var1) {
      this.state = var1;
   }

   public boolean isCancelled() {
      return this.cancelled;
   }

   public void setCancelled(boolean var1) {
      this.cancelled = var1;
   }

   public boolean isCancelable() {
      return this.cancelable;
   }

   public void setCancelable(boolean var1) {
      this.cancelable = var1;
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

   public TaskReason getReason() {
      return this.reason;
   }

   public void setReason(TaskReason var1) {
      this.reason = var1;
   }

   public XMLGregorianCalendar getQueueTime() {
      return this.queueTime;
   }

   public void setQueueTime(XMLGregorianCalendar var1) {
      this.queueTime = var1;
   }

   public XMLGregorianCalendar getStartTime() {
      return this.startTime;
   }

   public void setStartTime(XMLGregorianCalendar var1) {
      this.startTime = var1;
   }

   public XMLGregorianCalendar getCompleteTime() {
      return this.completeTime;
   }

   public void setCompleteTime(XMLGregorianCalendar var1) {
      this.completeTime = var1;
   }

   public int getEventChainId() {
      return this.eventChainId;
   }

   public void setEventChainId(int var1) {
      this.eventChainId = var1;
   }

   public String getChangeTag() {
      return this.changeTag;
   }

   public void setChangeTag(String var1) {
      this.changeTag = var1;
   }

   public String getParentTaskKey() {
      return this.parentTaskKey;
   }

   public void setParentTaskKey(String var1) {
      this.parentTaskKey = var1;
   }

   public String getRootTaskKey() {
      return this.rootTaskKey;
   }

   public void setRootTaskKey(String var1) {
      this.rootTaskKey = var1;
   }

   public String getActivationId() {
      return this.activationId;
   }

   public void setActivationId(String var1) {
      this.activationId = var1;
   }
}
