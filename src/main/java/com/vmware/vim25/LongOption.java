package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LongOption",
   propOrder = {"min", "max", "defaultValue"}
)
public class LongOption extends OptionType {
   protected long min;
   protected long max;
   protected long defaultValue;

   public long getMin() {
      return this.min;
   }

   public void setMin(long var1) {
      this.min = var1;
   }

   public long getMax() {
      return this.max;
   }

   public void setMax(long var1) {
      this.max = var1;
   }

   public long getDefaultValue() {
      return this.defaultValue;
   }

   public void setDefaultValue(long var1) {
      this.defaultValue = var1;
   }
}
