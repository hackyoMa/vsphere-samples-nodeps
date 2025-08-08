package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVsanInternalSystemVsanPhysicalDiskDiagnosticsResult",
   propOrder = {"diskUuid", "success", "failureReason"}
)
public class HostVsanInternalSystemVsanPhysicalDiskDiagnosticsResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String diskUuid;
   protected boolean success;
   protected String failureReason;

   public String getDiskUuid() {
      return this.diskUuid;
   }

   public void setDiskUuid(String var1) {
      this.diskUuid = var1;
   }

   public boolean isSuccess() {
      return this.success;
   }

   public void setSuccess(boolean var1) {
      this.success = var1;
   }

   public String getFailureReason() {
      return this.failureReason;
   }

   public void setFailureReason(String var1) {
      this.failureReason = var1;
   }
}
