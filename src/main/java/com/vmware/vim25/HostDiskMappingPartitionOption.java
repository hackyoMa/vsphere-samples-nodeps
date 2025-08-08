package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskMappingPartitionOption",
   propOrder = {"name", "fileSystem", "capacityInKb"}
)
public class HostDiskMappingPartitionOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String fileSystem;
   protected long capacityInKb;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getFileSystem() {
      return this.fileSystem;
   }

   public void setFileSystem(String var1) {
      this.fileSystem = var1;
   }

   public long getCapacityInKb() {
      return this.capacityInKb;
   }

   public void setCapacityInKb(long var1) {
      this.capacityInKb = var1;
   }
}
