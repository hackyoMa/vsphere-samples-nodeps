package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IntOption",
   propOrder = {"min", "max", "defaultValue"}
)
public class IntOption extends OptionType {
   protected int min;
   protected int max;
   protected int defaultValue;

   public int getMin() {
      return this.min;
   }

   public void setMin(int var1) {
      this.min = var1;
   }

   public int getMax() {
      return this.max;
   }

   public void setMax(int var1) {
      this.max = var1;
   }

   public int getDefaultValue() {
      return this.defaultValue;
   }

   public void setDefaultValue(int var1) {
      this.defaultValue = var1;
   }
}
