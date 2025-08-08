package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageResourceManagerStorageProfileStatistics",
   propOrder = {"profileId", "totalSpaceMB", "usedSpaceMB"}
)
public class StorageResourceManagerStorageProfileStatistics extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String profileId;
   protected long totalSpaceMB;
   protected long usedSpaceMB;

   public String getProfileId() {
      return this.profileId;
   }

   public void setProfileId(String var1) {
      this.profileId = var1;
   }

   public long getTotalSpaceMB() {
      return this.totalSpaceMB;
   }

   public void setTotalSpaceMB(long var1) {
      this.totalSpaceMB = var1;
   }

   public long getUsedSpaceMB() {
      return this.usedSpaceMB;
   }

   public void setUsedSpaceMB(long var1) {
      this.usedSpaceMB = var1;
   }
}
