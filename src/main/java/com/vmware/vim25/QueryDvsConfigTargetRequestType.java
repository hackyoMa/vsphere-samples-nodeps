package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryDvsConfigTargetRequestType",
   propOrder = {"_this", "host", "dvs"}
)
public class QueryDvsConfigTargetRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference host;
   protected ManagedObjectReference dvs;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public ManagedObjectReference getDvs() {
      return this.dvs;
   }

   public void setDvs(ManagedObjectReference var1) {
      this.dvs = var1;
   }
}
