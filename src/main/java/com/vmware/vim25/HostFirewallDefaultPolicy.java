package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFirewallDefaultPolicy",
   propOrder = {"incomingBlocked", "outgoingBlocked"}
)
public class HostFirewallDefaultPolicy extends DynamicData {
   protected Boolean incomingBlocked;
   protected Boolean outgoingBlocked;

   public Boolean isIncomingBlocked() {
      return this.incomingBlocked;
   }

   public void setIncomingBlocked(Boolean var1) {
      this.incomingBlocked = var1;
   }

   public Boolean isOutgoingBlocked() {
      return this.outgoingBlocked;
   }

   public void setOutgoingBlocked(Boolean var1) {
      this.outgoingBlocked = var1;
   }
}
