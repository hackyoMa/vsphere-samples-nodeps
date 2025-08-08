package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GenerateHostProfileTaskListRequestType",
   propOrder = {"_this", "configSpec", "host"}
)
public class GenerateHostProfileTaskListRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostConfigSpec configSpec;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostConfigSpec getConfigSpec() {
      return this.configSpec;
   }

   public void setConfigSpec(HostConfigSpec var1) {
      this.configSpec = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }
}
