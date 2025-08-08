package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostAccessControlEntry",
   propOrder = {"principal", "group", "accessMode"}
)
public class HostAccessControlEntry extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String principal;
   protected boolean group;
   @XmlElement(
      required = true
   )
   protected HostAccessMode accessMode;

   public String getPrincipal() {
      return this.principal;
   }

   public void setPrincipal(String var1) {
      this.principal = var1;
   }

   public boolean isGroup() {
      return this.group;
   }

   public void setGroup(boolean var1) {
      this.group = var1;
   }

   public HostAccessMode getAccessMode() {
      return this.accessMode;
   }

   public void setAccessMode(HostAccessMode var1) {
      this.accessMode = var1;
   }
}
