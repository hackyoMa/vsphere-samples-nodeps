package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QuiesceDatastoreIOForHAFailed",
   propOrder = {"host", "hostName", "ds", "dsName"}
)
public class QuiesceDatastoreIOForHAFailed extends ResourceInUse {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected String hostName;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference ds;
   @XmlElement(
      required = true
   )
   protected String dsName;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public ManagedObjectReference getDs() {
      return this.ds;
   }

   public void setDs(ManagedObjectReference var1) {
      this.ds = var1;
   }

   public String getDsName() {
      return this.dsName;
   }

   public void setDsName(String var1) {
      this.dsName = var1;
   }
}
