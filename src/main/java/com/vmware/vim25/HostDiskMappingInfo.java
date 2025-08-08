package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskMappingInfo",
   propOrder = {"physicalPartition", "name", "exclusive"}
)
public class HostDiskMappingInfo extends DynamicData {
   protected HostDiskMappingPartitionInfo physicalPartition;
   @XmlElement(
      required = true
   )
   protected String name;
   protected Boolean exclusive;

   public HostDiskMappingPartitionInfo getPhysicalPartition() {
      return this.physicalPartition;
   }

   public void setPhysicalPartition(HostDiskMappingPartitionInfo var1) {
      this.physicalPartition = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public Boolean isExclusive() {
      return this.exclusive;
   }

   public void setExclusive(Boolean var1) {
      this.exclusive = var1;
   }
}
