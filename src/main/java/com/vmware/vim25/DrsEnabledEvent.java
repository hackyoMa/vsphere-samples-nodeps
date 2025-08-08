package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DrsEnabledEvent",
   propOrder = {"behavior"}
)
public class DrsEnabledEvent extends ClusterEvent {
   @XmlElement(
      required = true
   )
   protected String behavior;

   public String getBehavior() {
      return this.behavior;
   }

   public void setBehavior(String var1) {
      this.behavior = var1;
   }
}
