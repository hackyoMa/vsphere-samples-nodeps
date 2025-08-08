package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NumericRange",
   propOrder = {"start", "end"}
)
public class NumericRange extends DynamicData {
   protected int start;
   protected int end;

   public int getStart() {
      return this.start;
   }

   public void setStart(int var1) {
      this.start = var1;
   }

   public int getEnd() {
      return this.end;
   }

   public void setEnd(int var1) {
      this.end = var1;
   }
}
