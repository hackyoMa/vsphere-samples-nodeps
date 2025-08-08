package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MethodDisabled",
   propOrder = {"source"}
)
public class MethodDisabled extends RuntimeFault {
   protected String source;

   public String getSource() {
      return this.source;
   }

   public void setSource(String var1) {
      this.source = var1;
   }
}
