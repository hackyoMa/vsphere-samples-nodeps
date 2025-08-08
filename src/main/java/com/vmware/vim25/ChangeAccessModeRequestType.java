package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ChangeAccessModeRequestType",
   propOrder = {"_this", "principal", "isGroup", "accessMode"}
)
public class ChangeAccessModeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String principal;
   protected boolean isGroup;
   @XmlElement(
      required = true
   )
   protected HostAccessMode accessMode;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getPrincipal() {
      return this.principal;
   }

   public void setPrincipal(String var1) {
      this.principal = var1;
   }

   public boolean isIsGroup() {
      return this.isGroup;
   }

   public void setIsGroup(boolean var1) {
      this.isGroup = var1;
   }

   public HostAccessMode getAccessMode() {
      return this.accessMode;
   }

   public void setAccessMode(HostAccessMode var1) {
      this.accessMode = var1;
   }
}
