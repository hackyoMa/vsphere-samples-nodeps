package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryFaultToleranceCompatibilityExRequestType",
   propOrder = {"_this", "forLegacyFt"}
)
public class QueryFaultToleranceCompatibilityExRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected Boolean forLegacyFt;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public Boolean isForLegacyFt() {
      return this.forLegacyFt;
   }

   public void setForLegacyFt(Boolean var1) {
      this.forLegacyFt = var1;
   }
}
