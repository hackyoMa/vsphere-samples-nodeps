package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DiskChangeExtent",
   propOrder = {"start", "length"}
)
public class DiskChangeExtent extends DynamicData {
   protected long start;
   protected long length;

   public long getStart() {
      return this.start;
   }

   public void setStart(long var1) {
      this.start = var1;
   }

   public long getLength() {
      return this.length;
   }

   public void setLength(long var1) {
      this.length = var1;
   }
}
