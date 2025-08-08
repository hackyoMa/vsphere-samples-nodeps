package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskDimensionsChs",
   propOrder = {"cylinder", "head", "sector"}
)
public class HostDiskDimensionsChs extends DynamicData {
   protected long cylinder;
   protected int head;
   protected int sector;

   public long getCylinder() {
      return this.cylinder;
   }

   public void setCylinder(long var1) {
      this.cylinder = var1;
   }

   public int getHead() {
      return this.head;
   }

   public void setHead(int var1) {
      this.head = var1;
   }

   public int getSector() {
      return this.sector;
   }

   public void setSector(int var1) {
      this.sector = var1;
   }
}
