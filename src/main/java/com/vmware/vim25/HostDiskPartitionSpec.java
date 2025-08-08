package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskPartitionSpec",
   propOrder = {"partitionFormat", "chs", "totalSectors", "partition"}
)
public class HostDiskPartitionSpec extends DynamicData {
   protected String partitionFormat;
   protected HostDiskDimensionsChs chs;
   protected Long totalSectors;
   protected List<HostDiskPartitionAttributes> partition;

   public String getPartitionFormat() {
      return this.partitionFormat;
   }

   public void setPartitionFormat(String var1) {
      this.partitionFormat = var1;
   }

   public HostDiskDimensionsChs getChs() {
      return this.chs;
   }

   public void setChs(HostDiskDimensionsChs var1) {
      this.chs = var1;
   }

   public Long getTotalSectors() {
      return this.totalSectors;
   }

   public void setTotalSectors(Long var1) {
      this.totalSectors = var1;
   }

   public List<HostDiskPartitionAttributes> getPartition() {
      if (this.partition == null) {
         this.partition = new ArrayList();
      }

      return this.partition;
   }
}
