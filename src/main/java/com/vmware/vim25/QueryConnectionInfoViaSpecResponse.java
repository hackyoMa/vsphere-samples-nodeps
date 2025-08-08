package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"returnval"}
)
@XmlRootElement(
   name = "QueryConnectionInfoViaSpecResponse"
)
public class QueryConnectionInfoViaSpecResponse {
   @XmlElement(
      required = true
   )
   protected HostConnectInfo returnval;

   public HostConnectInfo getReturnval() {
      return this.returnval;
   }

   public void setReturnval(HostConnectInfo var1) {
      this.returnval = var1;
   }
}
