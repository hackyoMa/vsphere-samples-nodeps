package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsNotAuthorized",
   propOrder = {"sessionExtensionKey", "dvsExtensionKey"}
)
public class DvsNotAuthorized extends DvsFault {
   protected String sessionExtensionKey;
   protected String dvsExtensionKey;

   public String getSessionExtensionKey() {
      return this.sessionExtensionKey;
   }

   public void setSessionExtensionKey(String var1) {
      this.sessionExtensionKey = var1;
   }

   public String getDvsExtensionKey() {
      return this.dvsExtensionKey;
   }

   public void setDvsExtensionKey(String var1) {
      this.dvsExtensionKey = var1;
   }
}
