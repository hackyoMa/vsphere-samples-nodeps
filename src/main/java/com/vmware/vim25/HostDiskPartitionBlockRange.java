package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskPartitionBlockRange",
   propOrder = {"partition", "type", "start", "end"}
)
public class HostDiskPartitionBlockRange extends DynamicData {
   protected Integer partition;
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected HostDiskDimensionsLba start;
   @XmlElement(
      required = true
   )
   protected HostDiskDimensionsLba end;

   public Integer getPartition() {
      return this.partition;
   }

   public void setPartition(Integer var1) {
      this.partition = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public HostDiskDimensionsLba getStart() {
      return this.start;
   }

   public void setStart(HostDiskDimensionsLba var1) {
      this.start = var1;
   }

   public HostDiskDimensionsLba getEnd() {
      return this.end;
   }

   public void setEnd(HostDiskDimensionsLba var1) {
      this.end = var1;
   }
}
