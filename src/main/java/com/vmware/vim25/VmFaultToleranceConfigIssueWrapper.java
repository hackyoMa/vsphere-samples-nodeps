package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmFaultToleranceConfigIssueWrapper",
   propOrder = {"entityName", "entity", "error"}
)
public class VmFaultToleranceConfigIssueWrapper extends VmFaultToleranceIssue {
   protected String entityName;
   protected ManagedObjectReference entity;
   protected LocalizedMethodFault error;

   public String getEntityName() {
      return this.entityName;
   }

   public void setEntityName(String var1) {
      this.entityName = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public LocalizedMethodFault getError() {
      return this.error;
   }

   public void setError(LocalizedMethodFault var1) {
      this.error = var1;
   }
}
