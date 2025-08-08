package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AutoStartPowerInfo",
   propOrder = {"key", "startOrder", "startDelay", "waitForHeartbeat", "startAction", "stopDelay", "stopAction"}
)
public class AutoStartPowerInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference key;
   protected int startOrder;
   protected int startDelay;
   @XmlElement(
      required = true
   )
   protected AutoStartWaitHeartbeatSetting waitForHeartbeat;
   @XmlElement(
      required = true
   )
   protected String startAction;
   protected int stopDelay;
   @XmlElement(
      required = true
   )
   protected String stopAction;

   public ManagedObjectReference getKey() {
      return this.key;
   }

   public void setKey(ManagedObjectReference var1) {
      this.key = var1;
   }

   public int getStartOrder() {
      return this.startOrder;
   }

   public void setStartOrder(int var1) {
      this.startOrder = var1;
   }

   public int getStartDelay() {
      return this.startDelay;
   }

   public void setStartDelay(int var1) {
      this.startDelay = var1;
   }

   public AutoStartWaitHeartbeatSetting getWaitForHeartbeat() {
      return this.waitForHeartbeat;
   }

   public void setWaitForHeartbeat(AutoStartWaitHeartbeatSetting var1) {
      this.waitForHeartbeat = var1;
   }

   public String getStartAction() {
      return this.startAction;
   }

   public void setStartAction(String var1) {
      this.startAction = var1;
   }

   public int getStopDelay() {
      return this.stopDelay;
   }

   public void setStopDelay(int var1) {
      this.stopDelay = var1;
   }

   public String getStopAction() {
      return this.stopAction;
   }

   public void setStopAction(String var1) {
      this.stopAction = var1;
   }
}
