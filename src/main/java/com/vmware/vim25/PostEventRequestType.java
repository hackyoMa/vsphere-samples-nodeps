package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PostEventRequestType",
   propOrder = {"_this", "eventToPost", "taskInfo"}
)
public class PostEventRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected Event eventToPost;
   protected TaskInfo taskInfo;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public Event getEventToPost() {
      return this.eventToPost;
   }

   public void setEventToPost(Event var1) {
      this.eventToPost = var1;
   }

   public TaskInfo getTaskInfo() {
      return this.taskInfo;
   }

   public void setTaskInfo(TaskInfo var1) {
      this.taskInfo = var1;
   }
}
