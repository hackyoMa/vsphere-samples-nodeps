package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterFailoverHostAdmissionControlInfoHostStatus",
   propOrder = {"host", "status"}
)
public class ClusterFailoverHostAdmissionControlInfoHostStatus extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus status;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public ManagedEntityStatus getStatus() {
      return this.status;
   }

   public void setStatus(ManagedEntityStatus var1) {
      this.status = var1;
   }
}
