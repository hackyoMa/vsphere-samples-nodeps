package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HbrManagerReplicationVmInfo",
   propOrder = {"state", "progressInfo", "imageId", "lastError"}
)
public class HbrManagerReplicationVmInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String state;
   protected ReplicationVmProgressInfo progressInfo;
   protected String imageId;
   protected LocalizedMethodFault lastError;

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public ReplicationVmProgressInfo getProgressInfo() {
      return this.progressInfo;
   }

   public void setProgressInfo(ReplicationVmProgressInfo var1) {
      this.progressInfo = var1;
   }

   public String getImageId() {
      return this.imageId;
   }

   public void setImageId(String var1) {
      this.imageId = var1;
   }

   public LocalizedMethodFault getLastError() {
      return this.lastError;
   }

   public void setLastError(LocalizedMethodFault var1) {
      this.lastError = var1;
   }
}
