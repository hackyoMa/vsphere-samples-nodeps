package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateConfigRequestType",
   propOrder = {"_this", "name", "config"}
)
public class UpdateConfigRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected String name;
   protected ResourceConfigSpec config;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ResourceConfigSpec getConfig() {
      return this.config;
   }

   public void setConfig(ResourceConfigSpec var1) {
      this.config = var1;
   }
}
