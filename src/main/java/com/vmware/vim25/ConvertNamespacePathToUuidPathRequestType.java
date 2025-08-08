package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ConvertNamespacePathToUuidPathRequestType",
   propOrder = {"_this", "datacenter", "namespaceUrl"}
)
public class ConvertNamespacePathToUuidPathRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference datacenter;
   @XmlElement(
      required = true
   )
   protected String namespaceUrl;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getDatacenter() {
      return this.datacenter;
   }

   public void setDatacenter(ManagedObjectReference var1) {
      this.datacenter = var1;
   }

   public String getNamespaceUrl() {
      return this.namespaceUrl;
   }

   public void setNamespaceUrl(String var1) {
      this.namespaceUrl = var1;
   }
}
