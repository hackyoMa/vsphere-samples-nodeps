package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLowLevelProvisioningManagerVmMigrationStatus",
   propOrder = {"migrationId", "type", "source", "consideredSuccessful"}
)
public class HostLowLevelProvisioningManagerVmMigrationStatus extends DynamicData {
   protected long migrationId;
   @XmlElement(
      required = true
   )
   protected String type;
   protected boolean source;
   protected boolean consideredSuccessful;

   public long getMigrationId() {
      return this.migrationId;
   }

   public void setMigrationId(long var1) {
      this.migrationId = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public boolean isSource() {
      return this.source;
   }

   public void setSource(boolean var1) {
      this.source = var1;
   }

   public boolean isConsideredSuccessful() {
      return this.consideredSuccessful;
   }

   public void setConsideredSuccessful(boolean var1) {
      this.consideredSuccessful = var1;
   }
}
