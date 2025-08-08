package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ServiceLocatorSAMLCredential",
   propOrder = {"token"}
)
public class ServiceLocatorSAMLCredential extends ServiceLocatorCredential {
   protected String token;

   public String getToken() {
      return this.token;
   }

   public void setToken(String var1) {
      this.token = var1;
   }
}
