package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AuthorizationPrivilege",
   propOrder = {"privId", "onParent", "name", "privGroupName"}
)
public class AuthorizationPrivilege extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String privId;
   protected boolean onParent;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String privGroupName;

   public String getPrivId() {
      return this.privId;
   }

   public void setPrivId(String var1) {
      this.privId = var1;
   }

   public boolean isOnParent() {
      return this.onParent;
   }

   public void setOnParent(boolean var1) {
      this.onParent = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getPrivGroupName() {
      return this.privGroupName;
   }

   public void setPrivGroupName(String var1) {
      this.privGroupName = var1;
   }
}
