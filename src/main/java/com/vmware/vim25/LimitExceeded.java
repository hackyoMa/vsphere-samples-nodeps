package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LimitExceeded",
   propOrder = {"property", "limit"}
)
public class LimitExceeded extends VimFault {
   protected String property;
   protected Integer limit;

   public String getProperty() {
      return this.property;
   }

   public void setProperty(String var1) {
      this.property = var1;
   }

   public Integer getLimit() {
      return this.limit;
   }

   public void setLimit(Integer var1) {
      this.limit = var1;
   }
}
