package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ScheduledTaskSpec",
   propOrder = {"name", "description", "enabled", "scheduler", "action", "notification"}
)
@XmlSeeAlso({ScheduledTaskInfo.class})
public class ScheduledTaskSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String description;
   protected boolean enabled;
   @XmlElement(
      required = true
   )
   protected TaskScheduler scheduler;
   @XmlElement(
      required = true
   )
   protected Action action;
   protected String notification;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public TaskScheduler getScheduler() {
      return this.scheduler;
   }

   public void setScheduler(TaskScheduler var1) {
      this.scheduler = var1;
   }

   public Action getAction() {
      return this.action;
   }

   public void setAction(Action var1) {
      this.action = var1;
   }

   public String getNotification() {
      return this.notification;
   }

   public void setNotification(String var1) {
      this.notification = var1;
   }
}
