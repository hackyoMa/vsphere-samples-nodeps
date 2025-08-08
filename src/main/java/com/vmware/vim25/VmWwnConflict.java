package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmWwnConflict",
   propOrder = {"vm", "host", "name", "wwn"}
)
public class VmWwnConflict extends InvalidVmConfig {
   protected ManagedObjectReference vm;
   protected ManagedObjectReference host;
   protected String name;
   protected Long wwn;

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

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public Long getWwn() {
      return this.wwn;
   }

   public void setWwn(Long var1) {
      this.wwn = var1;
   }
}
