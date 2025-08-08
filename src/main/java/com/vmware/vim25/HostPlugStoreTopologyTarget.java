package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPlugStoreTopologyTarget",
   propOrder = {"key", "transport"}
)
public class HostPlugStoreTopologyTarget extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   protected HostTargetTransport transport;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public HostTargetTransport getTransport() {
      return this.transport;
   }

   public void setTransport(HostTargetTransport var1) {
      this.transport = var1;
   }
}
