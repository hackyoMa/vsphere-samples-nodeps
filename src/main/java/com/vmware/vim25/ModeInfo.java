package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ModeInfo",
   propOrder = {"browse", "read", "modify", "use", "admin", "full"}
)
public class ModeInfo extends DynamicData {
   protected String browse;
   @XmlElement(
      required = true
   )
   protected String read;
   @XmlElement(
      required = true
   )
   protected String modify;
   @XmlElement(
      required = true
   )
   protected String use;
   protected String admin;
   @XmlElement(
      required = true
   )
   protected String full;

   public String getBrowse() {
      return this.browse;
   }

   public void setBrowse(String var1) {
      this.browse = var1;
   }

   public String getRead() {
      return this.read;
   }

   public void setRead(String var1) {
      this.read = var1;
   }

   public String getModify() {
      return this.modify;
   }

   public void setModify(String var1) {
      this.modify = var1;
   }

   public String getUse() {
      return this.use;
   }

   public void setUse(String var1) {
      this.use = var1;
   }

   public String getAdmin() {
      return this.admin;
   }

   public void setAdmin(String var1) {
      this.admin = var1;
   }

   public String getFull() {
      return this.full;
   }

   public void setFull(String var1) {
      this.full = var1;
   }
}
