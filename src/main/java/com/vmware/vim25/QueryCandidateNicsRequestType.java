package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryCandidateNicsRequestType",
   propOrder = {"_this", "iScsiHbaName"}
)
public class QueryCandidateNicsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String iScsiHbaName;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getIScsiHbaName() {
      return this.iScsiHbaName;
   }

   public void setIScsiHbaName(String var1) {
      this.iScsiHbaName = var1;
   }
}
