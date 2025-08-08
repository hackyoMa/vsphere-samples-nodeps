package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MigrationHostWarningEvent",
   propOrder = {"dstHost"}
)
public class MigrationHostWarningEvent extends MigrationEvent {
   @XmlElement(
      required = true
   )
   protected HostEventArgument dstHost;

   public HostEventArgument getDstHost() {
      return this.dstHost;
   }

   public void setDstHost(HostEventArgument var1) {
      this.dstHost = var1;
   }
}
