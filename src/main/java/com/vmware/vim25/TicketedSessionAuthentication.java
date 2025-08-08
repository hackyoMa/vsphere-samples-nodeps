package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TicketedSessionAuthentication",
   propOrder = {"ticket"}
)
public class TicketedSessionAuthentication extends GuestAuthentication {
   @XmlElement(
      required = true
   )
   protected String ticket;

   public String getTicket() {
      return this.ticket;
   }

   public void setTicket(String var1) {
      this.ticket = var1;
   }
}
