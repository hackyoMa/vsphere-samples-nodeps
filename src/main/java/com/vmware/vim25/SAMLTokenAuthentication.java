package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SAMLTokenAuthentication",
   propOrder = {"token", "username"}
)
public class SAMLTokenAuthentication extends GuestAuthentication {
   @XmlElement(
      required = true
   )
   protected String token;
   protected String username;

   public String getToken() {
      return this.token;
   }

   public void setToken(String var1) {
      this.token = var1;
   }

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String var1) {
      this.username = var1;
   }
}
