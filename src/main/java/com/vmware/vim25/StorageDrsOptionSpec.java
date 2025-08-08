package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageDrsOptionSpec",
   propOrder = {"option"}
)
public class StorageDrsOptionSpec extends ArrayUpdateSpec {
   protected OptionValue option;

   public OptionValue getOption() {
      return this.option;
   }

   public void setOption(OptionValue var1) {
      this.option = var1;
   }
}
