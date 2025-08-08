package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DiskChangeInfo",
   propOrder = {"startOffset", "length", "changedArea"}
)
public class DiskChangeInfo extends DynamicData {
   protected long startOffset;
   protected long length;
   protected List<DiskChangeExtent> changedArea;

   public long getStartOffset() {
      return this.startOffset;
   }

   public void setStartOffset(long var1) {
      this.startOffset = var1;
   }

   public long getLength() {
      return this.length;
   }

   public void setLength(long var1) {
      this.length = var1;
   }

   public List<DiskChangeExtent> getChangedArea() {
      if (this.changedArea == null) {
         this.changedArea = new ArrayList();
      }

      return this.changedArea;
   }
}
