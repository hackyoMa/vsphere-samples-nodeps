package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"returnval"}
)
@XmlRootElement(
   name = "QueryTargetCapabilitiesResponse"
)
public class QueryTargetCapabilitiesResponse {
   protected HostCapability returnval;

   public HostCapability getReturnval() {
      return this.returnval;
   }

   public void setReturnval(HostCapability var1) {
      this.returnval = var1;
   }
}
