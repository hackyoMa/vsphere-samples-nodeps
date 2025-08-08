package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MksConnectionLimitReached",
   propOrder = {"connectionLimit"}
)
public class MksConnectionLimitReached extends InvalidState {
   protected int connectionLimit;

   public int getConnectionLimit() {
      return this.connectionLimit;
   }

   public void setConnectionLimit(int var1) {
      this.connectionLimit = var1;
   }
}
