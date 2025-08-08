package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VAppEntityConfigInfo",
   propOrder = {"key", "tag", "startOrder", "startDelay", "waitingForGuest", "startAction", "stopDelay", "stopAction", "destroyWithParent"}
)
public class VAppEntityConfigInfo extends DynamicData {
   protected ManagedObjectReference key;
   protected String tag;
   protected Integer startOrder;
   protected Integer startDelay;
   protected Boolean waitingForGuest;
   protected String startAction;
   protected Integer stopDelay;
   protected String stopAction;
   protected Boolean destroyWithParent;

   public ManagedObjectReference getKey() {
      return this.key;
   }

   public void setKey(ManagedObjectReference var1) {
      this.key = var1;
   }

   public String getTag() {
      return this.tag;
   }

   public void setTag(String var1) {
      this.tag = var1;
   }

   public Integer getStartOrder() {
      return this.startOrder;
   }

   public void setStartOrder(Integer var1) {
      this.startOrder = var1;
   }

   public Integer getStartDelay() {
      return this.startDelay;
   }

   public void setStartDelay(Integer var1) {
      this.startDelay = var1;
   }

   public Boolean isWaitingForGuest() {
      return this.waitingForGuest;
   }

   public void setWaitingForGuest(Boolean var1) {
      this.waitingForGuest = var1;
   }

   public String getStartAction() {
      return this.startAction;
   }

   public void setStartAction(String var1) {
      this.startAction = var1;
   }

   public Integer getStopDelay() {
      return this.stopDelay;
   }

   public void setStopDelay(Integer var1) {
      this.stopDelay = var1;
   }

   public String getStopAction() {
      return this.stopAction;
   }

   public void setStopAction(String var1) {
      this.stopAction = var1;
   }

   public Boolean isDestroyWithParent() {
      return this.destroyWithParent;
   }

   public void setDestroyWithParent(Boolean var1) {
      this.destroyWithParent = var1;
   }
}
