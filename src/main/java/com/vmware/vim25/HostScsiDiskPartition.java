package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostScsiDiskPartition",
   propOrder = {"diskName", "partition"}
)
public class HostScsiDiskPartition extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String diskName;
   protected int partition;

   public String getDiskName() {
      return this.diskName;
   }

   public void setDiskName(String var1) {
      this.diskName = var1;
   }

   public int getPartition() {
      return this.partition;
   }

   public void setPartition(int var1) {
      this.partition = var1;
   }
}
