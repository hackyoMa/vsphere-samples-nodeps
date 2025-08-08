package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryPartitionCreateDescRequestType",
   propOrder = {"_this", "diskUuid", "diagnosticType"}
)
public class QueryPartitionCreateDescRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String diskUuid;
   @XmlElement(
      required = true
   )
   protected String diagnosticType;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getDiskUuid() {
      return this.diskUuid;
   }

   public void setDiskUuid(String var1) {
      this.diskUuid = var1;
   }

   public String getDiagnosticType() {
      return this.diagnosticType;
   }

   public void setDiagnosticType(String var1) {
      this.diagnosticType = var1;
   }
}
