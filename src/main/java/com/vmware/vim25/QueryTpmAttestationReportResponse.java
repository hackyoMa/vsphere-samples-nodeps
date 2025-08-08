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
   name = "QueryTpmAttestationReportResponse"
)
public class QueryTpmAttestationReportResponse {
   protected HostTpmAttestationReport returnval;

   public HostTpmAttestationReport getReturnval() {
      return this.returnval;
   }

   public void setReturnval(HostTpmAttestationReport var1) {
      this.returnval = var1;
   }
}
