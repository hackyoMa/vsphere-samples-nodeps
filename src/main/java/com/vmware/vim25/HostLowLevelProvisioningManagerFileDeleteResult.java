package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLowLevelProvisioningManagerFileDeleteResult",
   propOrder = {"fileName", "fault"}
)
public class HostLowLevelProvisioningManagerFileDeleteResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String fileName;
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault fault;

   public String getFileName() {
      return this.fileName;
   }

   public void setFileName(String var1) {
      this.fileName = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
