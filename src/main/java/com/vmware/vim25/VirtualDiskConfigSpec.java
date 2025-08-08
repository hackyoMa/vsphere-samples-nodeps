package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskConfigSpec",
   propOrder = {"diskMoveType", "migrateCache"}
)
public class VirtualDiskConfigSpec extends VirtualDeviceConfigSpec {
   protected String diskMoveType;
   protected Boolean migrateCache;

   public String getDiskMoveType() {
      return this.diskMoveType;
   }

   public void setDiskMoveType(String var1) {
      this.diskMoveType = var1;
   }

   public Boolean isMigrateCache() {
      return this.migrateCache;
   }

   public void setMigrateCache(Boolean var1) {
      this.migrateCache = var1;
   }
}
