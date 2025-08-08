package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UserSearchResult",
   propOrder = {"principal", "fullName", "group"}
)
@XmlSeeAlso({PosixUserSearchResult.class})
public class UserSearchResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String principal;
   protected String fullName;
   protected boolean group;

   public String getPrincipal() {
      return this.principal;
   }

   public void setPrincipal(String var1) {
      this.principal = var1;
   }

   public String getFullName() {
      return this.fullName;
   }

   public void setFullName(String var1) {
      this.fullName = var1;
   }

   public boolean isGroup() {
      return this.group;
   }

   public void setGroup(boolean var1) {
      this.group = var1;
   }
}
