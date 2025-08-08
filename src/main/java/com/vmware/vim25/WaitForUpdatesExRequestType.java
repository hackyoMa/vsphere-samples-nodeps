package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "WaitForUpdatesExRequestType",
   propOrder = {"_this", "version", "options"}
)
public class WaitForUpdatesExRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected String version;
   protected WaitOptions options;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public WaitOptions getOptions() {
      return this.options;
   }

   public void setOptions(WaitOptions var1) {
      this.options = var1;
   }
}
