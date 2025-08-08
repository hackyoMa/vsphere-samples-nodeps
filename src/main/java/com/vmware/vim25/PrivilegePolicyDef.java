package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PrivilegePolicyDef",
   propOrder = {"createPrivilege", "readPrivilege", "updatePrivilege", "deletePrivilege"}
)
public class PrivilegePolicyDef extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String createPrivilege;
   @XmlElement(
      required = true
   )
   protected String readPrivilege;
   @XmlElement(
      required = true
   )
   protected String updatePrivilege;
   @XmlElement(
      required = true
   )
   protected String deletePrivilege;

   public String getCreatePrivilege() {
      return this.createPrivilege;
   }

   public void setCreatePrivilege(String var1) {
      this.createPrivilege = var1;
   }

   public String getReadPrivilege() {
      return this.readPrivilege;
   }

   public void setReadPrivilege(String var1) {
      this.readPrivilege = var1;
   }

   public String getUpdatePrivilege() {
      return this.updatePrivilege;
   }

   public void setUpdatePrivilege(String var1) {
      this.updatePrivilege = var1;
   }

   public String getDeletePrivilege() {
      return this.deletePrivilege;
   }

   public void setDeletePrivilege(String var1) {
      this.deletePrivilege = var1;
   }
}
