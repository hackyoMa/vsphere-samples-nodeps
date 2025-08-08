package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatabaseSizeParam",
   propOrder = {"inventoryDesc", "perfStatsDesc"}
)
public class DatabaseSizeParam extends DynamicData {
   @XmlElement(
      required = true
   )
   protected InventoryDescription inventoryDesc;
   protected PerformanceStatisticsDescription perfStatsDesc;

   public InventoryDescription getInventoryDesc() {
      return this.inventoryDesc;
   }

   public void setInventoryDesc(InventoryDescription var1) {
      this.inventoryDesc = var1;
   }

   public PerformanceStatisticsDescription getPerfStatsDesc() {
      return this.perfStatsDesc;
   }

   public void setPerfStatsDesc(PerformanceStatisticsDescription var1) {
      this.perfStatsDesc = var1;
   }
}
