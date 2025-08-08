package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OptionType",
   propOrder = {"valueIsReadonly"}
)
@XmlSeeAlso({StringOption.class, FloatOption.class, ChoiceOption.class, LongOption.class, IntOption.class, BoolOption.class})
public class OptionType extends DynamicData {
   protected Boolean valueIsReadonly;

   public Boolean isValueIsReadonly() {
      return this.valueIsReadonly;
   }

   public void setValueIsReadonly(Boolean var1) {
      this.valueIsReadonly = var1;
   }
}
