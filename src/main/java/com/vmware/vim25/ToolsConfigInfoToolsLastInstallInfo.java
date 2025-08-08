package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ToolsConfigInfoToolsLastInstallInfo",
   propOrder = {"counter", "fault"}
)
public class ToolsConfigInfoToolsLastInstallInfo extends DynamicData {
   protected int counter;
   protected LocalizedMethodFault fault;

   public int getCounter() {
      return this.counter;
   }

   public void setCounter(int var1) {
      this.counter = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
