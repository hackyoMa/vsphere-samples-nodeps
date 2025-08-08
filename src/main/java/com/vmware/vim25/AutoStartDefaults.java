package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AutoStartDefaults",
   propOrder = {"enabled", "startDelay", "stopDelay", "waitForHeartbeat", "stopAction"}
)
public class AutoStartDefaults extends DynamicData {
   protected Boolean enabled;
   protected Integer startDelay;
   protected Integer stopDelay;
   protected Boolean waitForHeartbeat;
   protected String stopAction;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public Integer getStartDelay() {
      return this.startDelay;
   }

   public void setStartDelay(Integer var1) {
      this.startDelay = var1;
   }

   public Integer getStopDelay() {
      return this.stopDelay;
   }

   public void setStopDelay(Integer var1) {
      this.stopDelay = var1;
   }

   public Boolean isWaitForHeartbeat() {
      return this.waitForHeartbeat;
   }

   public void setWaitForHeartbeat(Boolean var1) {
      this.waitForHeartbeat = var1;
   }

   public String getStopAction() {
      return this.stopAction;
   }

   public void setStopAction(String var1) {
      this.stopAction = var1;
   }
}
