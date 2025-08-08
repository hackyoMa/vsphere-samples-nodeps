package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"returnval"}
)
@XmlRootElement(
   name = "QueryConfigTargetResponse"
)
public class QueryConfigTargetResponse {
   protected ConfigTarget returnval;

   public ConfigTarget getReturnval() {
      return this.returnval;
   }

   public void setReturnval(ConfigTarget var1) {
      this.returnval = var1;
   }
}
