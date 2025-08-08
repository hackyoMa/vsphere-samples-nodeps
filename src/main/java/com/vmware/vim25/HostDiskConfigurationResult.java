package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDiskConfigurationResult",
   propOrder = {"devicePath", "success", "fault"}
)
public class HostDiskConfigurationResult extends DynamicData {
   protected String devicePath;
   protected Boolean success;
   protected LocalizedMethodFault fault;

   public String getDevicePath() {
      return this.devicePath;
   }

   public void setDevicePath(String var1) {
      this.devicePath = var1;
   }

   public Boolean isSuccess() {
      return this.success;
   }

   public void setSuccess(Boolean var1) {
      this.success = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
