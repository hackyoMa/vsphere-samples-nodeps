package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "BatchResult",
   propOrder = {"result", "hostKey", "ds", "fault"}
)
public class BatchResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String result;
   @XmlElement(
      required = true
   )
   protected String hostKey;
   protected ManagedObjectReference ds;
   protected LocalizedMethodFault fault;

   public String getResult() {
      return this.result;
   }

   public void setResult(String var1) {
      this.result = var1;
   }

   public String getHostKey() {
      return this.hostKey;
   }

   public void setHostKey(String var1) {
      this.hostKey = var1;
   }

   public ManagedObjectReference getDs() {
      return this.ds;
   }

   public void setDs(ManagedObjectReference var1) {
      this.ds = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
