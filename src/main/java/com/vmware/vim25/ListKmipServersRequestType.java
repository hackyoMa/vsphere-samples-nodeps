package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ListKmipServersRequestType",
   propOrder = {"_this", "limit"}
)
public class ListKmipServersRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected Integer limit;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public Integer getLimit() {
      return this.limit;
   }

   public void setLimit(Integer var1) {
      this.limit = var1;
   }
}
