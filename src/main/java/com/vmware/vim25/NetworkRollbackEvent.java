package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetworkRollbackEvent",
   propOrder = {"methodName", "transactionId"}
)
public class NetworkRollbackEvent extends Event {
   @XmlElement(
      required = true
   )
   protected String methodName;
   @XmlElement(
      required = true
   )
   protected String transactionId;

   public String getMethodName() {
      return this.methodName;
   }

   public void setMethodName(String var1) {
      this.methodName = var1;
   }

   public String getTransactionId() {
      return this.transactionId;
   }

   public void setTransactionId(String var1) {
      this.transactionId = var1;
   }
}
