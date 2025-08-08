package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "TaskInProgressFault",
   targetNamespace = "urn:vim25"
)
public class TaskInProgressFaultMsg extends Exception {
   private TaskInProgress faultInfo;

   public TaskInProgressFaultMsg(String var1, TaskInProgress var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public TaskInProgressFaultMsg(String var1, TaskInProgress var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public TaskInProgress getFaultInfo() {
      return this.faultInfo;
   }
}
