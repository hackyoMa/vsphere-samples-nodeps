package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmHealthMonitoringStateChangedEvent",
   propOrder = {"state", "prevState"}
)
public class VmHealthMonitoringStateChangedEvent extends ClusterEvent {
   @XmlElement(
      required = true
   )
   protected String state;
   protected String prevState;

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public String getPrevState() {
      return this.prevState;
   }

   public void setPrevState(String var1) {
      this.prevState = var1;
   }
}
