package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateTaskRequestType",
   propOrder = {"_this", "obj", "taskTypeId", "initiatedBy", "cancelable", "parentTaskKey", "activationId"}
)
public class CreateTaskRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference obj;
   @XmlElement(
      required = true
   )
   protected String taskTypeId;
   protected String initiatedBy;
   protected boolean cancelable;
   protected String parentTaskKey;
   protected String activationId;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getObj() {
      return this.obj;
   }

   public void setObj(ManagedObjectReference var1) {
      this.obj = var1;
   }

   public String getTaskTypeId() {
      return this.taskTypeId;
   }

   public void setTaskTypeId(String var1) {
      this.taskTypeId = var1;
   }

   public String getInitiatedBy() {
      return this.initiatedBy;
   }

   public void setInitiatedBy(String var1) {
      this.initiatedBy = var1;
   }

   public boolean isCancelable() {
      return this.cancelable;
   }

   public void setCancelable(boolean var1) {
      this.cancelable = var1;
   }

   public String getParentTaskKey() {
      return this.parentTaskKey;
   }

   public void setParentTaskKey(String var1) {
      this.parentTaskKey = var1;
   }

   public String getActivationId() {
      return this.activationId;
   }

   public void setActivationId(String var1) {
      this.activationId = var1;
   }
}
