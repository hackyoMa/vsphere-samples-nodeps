package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskDimensionsLba",
   propOrder = {"blockSize", "block"}
)
public class HostDiskDimensionsLba extends DynamicData {
   protected int blockSize;
   protected long block;

   public int getBlockSize() {
      return this.blockSize;
   }

   public void setBlockSize(int var1) {
      this.blockSize = var1;
   }

   public long getBlock() {
      return this.block;
   }

   public void setBlock(long var1) {
      this.block = var1;
   }
}
