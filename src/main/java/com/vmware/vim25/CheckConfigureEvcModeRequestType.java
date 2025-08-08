package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CheckConfigureEvcModeRequestType",
   propOrder = {"_this", "evcModeKey"}
)
public class CheckConfigureEvcModeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String evcModeKey;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getEvcModeKey() {
      return this.evcModeKey;
   }

   public void setEvcModeKey(String var1) {
      this.evcModeKey = var1;
   }
}
