package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FloatOption",
   propOrder = {"min", "max", "defaultValue"}
)
public class FloatOption extends OptionType {
   protected float min;
   protected float max;
   protected float defaultValue;

   public float getMin() {
      return this.min;
   }

   public void setMin(float var1) {
      this.min = var1;
   }

   public float getMax() {
      return this.max;
   }

   public void setMax(float var1) {
      this.max = var1;
   }

   public float getDefaultValue() {
      return this.defaultValue;
   }

   public void setDefaultValue(float var1) {
      this.defaultValue = var1;
   }
}
