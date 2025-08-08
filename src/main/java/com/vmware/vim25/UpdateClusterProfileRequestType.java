package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateClusterProfileRequestType",
   propOrder = {"_this", "config"}
)
public class UpdateClusterProfileRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ClusterProfileConfigSpec config;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ClusterProfileConfigSpec getConfig() {
      return this.config;
   }

   public void setConfig(ClusterProfileConfigSpec var1) {
      this.config = var1;
   }
}
