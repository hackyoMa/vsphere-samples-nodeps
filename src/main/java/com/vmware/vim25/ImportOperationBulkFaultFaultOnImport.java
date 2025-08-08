package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ImportOperationBulkFaultFaultOnImport",
   propOrder = {"entityType", "key", "fault"}
)
public class ImportOperationBulkFaultFaultOnImport extends DynamicData {
   protected String entityType;
   protected String key;
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault fault;

   public String getEntityType() {
      return this.entityType;
   }

   public void setEntityType(String var1) {
      this.entityType = var1;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
