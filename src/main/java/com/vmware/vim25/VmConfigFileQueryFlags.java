package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmConfigFileQueryFlags",
   propOrder = {"configVersion", "encryption"}
)
public class VmConfigFileQueryFlags extends DynamicData {
   protected boolean configVersion;
   protected Boolean encryption;

   public boolean isConfigVersion() {
      return this.configVersion;
   }

   public void setConfigVersion(boolean var1) {
      this.configVersion = var1;
   }

   public Boolean isEncryption() {
      return this.encryption;
   }

   public void setEncryption(Boolean var1) {
      this.encryption = var1;
   }
}
