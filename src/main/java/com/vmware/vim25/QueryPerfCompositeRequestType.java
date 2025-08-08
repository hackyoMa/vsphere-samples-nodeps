package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryPerfCompositeRequestType",
   propOrder = {"_this", "querySpec"}
)
public class QueryPerfCompositeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected PerfQuerySpec querySpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public PerfQuerySpec getQuerySpec() {
      return this.querySpec;
   }

   public void setQuerySpec(PerfQuerySpec var1) {
      this.querySpec = var1;
   }
}
