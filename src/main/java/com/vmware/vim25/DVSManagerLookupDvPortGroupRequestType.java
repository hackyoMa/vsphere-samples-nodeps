package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSManagerLookupDvPortGroupRequestType",
   propOrder = {"_this", "switchUuid", "portgroupKey"}
)
public class DVSManagerLookupDvPortGroupRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String switchUuid;
   @XmlElement(
      required = true
   )
   protected String portgroupKey;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getSwitchUuid() {
      return this.switchUuid;
   }

   public void setSwitchUuid(String var1) {
      this.switchUuid = var1;
   }

   public String getPortgroupKey() {
      return this.portgroupKey;
   }

   public void setPortgroupKey(String var1) {
      this.portgroupKey = var1;
   }
}
