package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationCustomIpGenerator",
   propOrder = {"argument"}
)
public class CustomizationCustomIpGenerator extends CustomizationIpGenerator {
   protected String argument;

   public String getArgument() {
      return this.argument;
   }

   public void setArgument(String var1) {
      this.argument = var1;
   }
}
