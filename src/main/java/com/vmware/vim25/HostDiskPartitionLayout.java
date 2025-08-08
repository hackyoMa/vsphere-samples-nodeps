package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskPartitionLayout",
   propOrder = {"total", "partition"}
)
public class HostDiskPartitionLayout extends DynamicData {
   protected HostDiskDimensionsLba total;
   @XmlElement(
      required = true
   )
   protected List<HostDiskPartitionBlockRange> partition;

   public HostDiskDimensionsLba getTotal() {
      return this.total;
   }

   public void setTotal(HostDiskDimensionsLba var1) {
      this.total = var1;
   }

   public List<HostDiskPartitionBlockRange> getPartition() {
      if (this.partition == null) {
         this.partition = new ArrayList();
      }

      return this.partition;
   }
}
