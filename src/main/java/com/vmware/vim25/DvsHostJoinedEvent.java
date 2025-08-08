package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsHostJoinedEvent",
   propOrder = {"hostJoined"}
)
public class DvsHostJoinedEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected HostEventArgument hostJoined;

   public HostEventArgument getHostJoined() {
      return this.hostJoined;
   }

   public void setHostJoined(HostEventArgument var1) {
      this.hostJoined = var1;
   }
}
