package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanClusterConfigInfoHostDefaultInfo",
   propOrder = {"uuid", "autoClaimStorage", "checksumEnabled"}
)
public class VsanClusterConfigInfoHostDefaultInfo extends DynamicData {
   protected String uuid;
   protected Boolean autoClaimStorage;
   protected Boolean checksumEnabled;

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public Boolean isAutoClaimStorage() {
      return this.autoClaimStorage;
   }

   public void setAutoClaimStorage(Boolean var1) {
      this.autoClaimStorage = var1;
   }

   public Boolean isChecksumEnabled() {
      return this.checksumEnabled;
   }

   public void setChecksumEnabled(Boolean var1) {
      this.checksumEnabled = var1;
   }
}
