package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VVolVmConfigFileUpdateResultFailedVmConfigFileInfo",
   propOrder = {"targetConfigVVolId", "fault"}
)
public class VVolVmConfigFileUpdateResultFailedVmConfigFileInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String targetConfigVVolId;
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault fault;

   public String getTargetConfigVVolId() {
      return this.targetConfigVVolId;
   }

   public void setTargetConfigVVolId(String var1) {
      this.targetConfigVVolId = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
