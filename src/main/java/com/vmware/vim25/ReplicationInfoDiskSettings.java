package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReplicationInfoDiskSettings",
   propOrder = {"key", "diskReplicationId"}
)
public class ReplicationInfoDiskSettings extends DynamicData {
   protected int key;
   @XmlElement(
      required = true
   )
   protected String diskReplicationId;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public String getDiskReplicationId() {
      return this.diskReplicationId;
   }

   public void setDiskReplicationId(String var1) {
      this.diskReplicationId = var1;
   }
}
