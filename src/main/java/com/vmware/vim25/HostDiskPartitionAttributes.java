package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskPartitionAttributes",
   propOrder = {"partition", "startSector", "endSector", "type", "guid", "logical", "attributes", "partitionAlignment"}
)
public class HostDiskPartitionAttributes extends DynamicData {
   protected int partition;
   protected long startSector;
   protected long endSector;
   @XmlElement(
      required = true
   )
   protected String type;
   protected String guid;
   protected boolean logical;
   protected byte attributes;
   protected Long partitionAlignment;

   public int getPartition() {
      return this.partition;
   }

   public void setPartition(int var1) {
      this.partition = var1;
   }

   public long getStartSector() {
      return this.startSector;
   }

   public void setStartSector(long var1) {
      this.startSector = var1;
   }

   public long getEndSector() {
      return this.endSector;
   }

   public void setEndSector(long var1) {
      this.endSector = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getGuid() {
      return this.guid;
   }

   public void setGuid(String var1) {
      this.guid = var1;
   }

   public boolean isLogical() {
      return this.logical;
   }

   public void setLogical(boolean var1) {
      this.logical = var1;
   }

   public byte getAttributes() {
      return this.attributes;
   }

   public void setAttributes(byte var1) {
      this.attributes = var1;
   }

   public Long getPartitionAlignment() {
      return this.partitionAlignment;
   }

   public void setPartitionAlignment(Long var1) {
      this.partitionAlignment = var1;
   }
}
