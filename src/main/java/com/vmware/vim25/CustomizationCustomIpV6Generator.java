package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationCustomIpV6Generator",
   propOrder = {"argument"}
)
public class CustomizationCustomIpV6Generator extends CustomizationIpV6Generator {
   protected String argument;

   public String getArgument() {
      return this.argument;
   }

   public void setArgument(String var1) {
      this.argument = var1;
   }
}
