package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DasHostFailedEvent",
   propOrder = {"failedHost"}
)
public class DasHostFailedEvent extends ClusterEvent {
   @XmlElement(
      required = true
   )
   protected HostEventArgument failedHost;

   public HostEventArgument getFailedHost() {
      return this.failedHost;
   }

   public void setFailedHost(HostEventArgument var1) {
      this.failedHost = var1;
   }
}
