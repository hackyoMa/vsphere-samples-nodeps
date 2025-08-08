package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CheckResult",
   propOrder = {"vm", "host", "warning", "error"}
)
public class CheckResult extends DynamicData {
   protected ManagedObjectReference vm;
   protected ManagedObjectReference host;
   protected List<LocalizedMethodFault> warning;
   protected List<LocalizedMethodFault> error;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public List<LocalizedMethodFault> getWarning() {
      if (this.warning == null) {
         this.warning = new ArrayList();
      }

      return this.warning;
   }

   public List<LocalizedMethodFault> getError() {
      if (this.error == null) {
         this.error = new ArrayList();
      }

      return this.error;
   }
}
