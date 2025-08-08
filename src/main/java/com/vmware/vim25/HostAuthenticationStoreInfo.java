package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostAuthenticationStoreInfo",
   propOrder = {"enabled"}
)
@XmlSeeAlso({HostLocalAuthenticationInfo.class, HostDirectoryStoreInfo.class})
public class HostAuthenticationStoreInfo extends DynamicData {
   protected boolean enabled;

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }
}
