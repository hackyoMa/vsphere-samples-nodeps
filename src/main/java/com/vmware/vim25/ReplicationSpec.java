package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReplicationSpec",
   propOrder = {"replicationGroupId"}
)
public class ReplicationSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ReplicationGroupId replicationGroupId;

   public ReplicationGroupId getReplicationGroupId() {
      return this.replicationGroupId;
   }

   public void setReplicationGroupId(ReplicationGroupId var1) {
      this.replicationGroupId = var1;
   }
}
