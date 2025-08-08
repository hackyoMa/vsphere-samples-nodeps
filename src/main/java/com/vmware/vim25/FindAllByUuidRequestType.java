package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FindAllByUuidRequestType",
   propOrder = {"_this", "datacenter", "uuid", "vmSearch", "instanceUuid"}
)
public class FindAllByUuidRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference datacenter;
   @XmlElement(
      required = true
   )
   protected String uuid;
   protected boolean vmSearch;
   protected Boolean instanceUuid;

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

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public boolean isVmSearch() {
      return this.vmSearch;
   }

   public void setVmSearch(boolean var1) {
      this.vmSearch = var1;
   }

   public Boolean isInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(Boolean var1) {
      this.instanceUuid = var1;
   }
}
