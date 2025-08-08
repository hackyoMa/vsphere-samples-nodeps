package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NvdimmRegionInfo",
   propOrder = {"regionId", "setId", "rangeType", "startAddr", "size", "offset"}
)
public class NvdimmRegionInfo extends DynamicData {
   protected int regionId;
   protected int setId;
   @XmlElement(
      required = true
   )
   protected String rangeType;
   protected long startAddr;
   protected long size;
   protected long offset;

   public int getRegionId() {
      return this.regionId;
   }

   public void setRegionId(int var1) {
      this.regionId = var1;
   }

   public int getSetId() {
      return this.setId;
   }

   public void setSetId(int var1) {
      this.setId = var1;
   }

   public String getRangeType() {
      return this.rangeType;
   }

   public void setRangeType(String var1) {
      this.rangeType = var1;
   }

   public long getStartAddr() {
      return this.startAddr;
   }

   public void setStartAddr(long var1) {
      this.startAddr = var1;
   }

   public long getSize() {
      return this.size;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public long getOffset() {
      return this.offset;
   }

   public void setOffset(long var1) {
      this.offset = var1;
   }
}
