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
   name = "AcquireGenericServiceTicketResponse"
)
public class AcquireGenericServiceTicketResponse {
   @XmlElement(
      required = true
   )
   protected SessionManagerGenericServiceTicket returnval;

   public SessionManagerGenericServiceTicket getReturnval() {
      return this.returnval;
   }

   public void setReturnval(SessionManagerGenericServiceTicket var1) {
      this.returnval = var1;
   }
}
