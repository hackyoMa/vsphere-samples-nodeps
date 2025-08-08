package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DisallowedOperationOnFailoverHost",
   propOrder = {"host", "hostname"}
)
public class DisallowedOperationOnFailoverHost extends RuntimeFault {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected String hostname;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public String getHostname() {
      return this.hostname;
   }

   public void setHostname(String var1) {
      this.hostname = var1;
   }
}
