package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MigrationResourceWarningEvent",
   propOrder = {"dstPool", "dstHost"}
)
public class MigrationResourceWarningEvent extends MigrationEvent {
   @XmlElement(
      required = true
   )
   protected ResourcePoolEventArgument dstPool;
   @XmlElement(
      required = true
   )
   protected HostEventArgument dstHost;

   public ResourcePoolEventArgument getDstPool() {
      return this.dstPool;
   }

   public void setDstPool(ResourcePoolEventArgument var1) {
      this.dstPool = var1;
   }

   public HostEventArgument getDstHost() {
      return this.dstHost;
   }

   public void setDstHost(HostEventArgument var1) {
      this.dstHost = var1;
   }
}
