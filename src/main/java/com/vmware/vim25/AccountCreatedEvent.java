package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AccountCreatedEvent",
   propOrder = {"spec", "group"}
)
public class AccountCreatedEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected HostAccountSpec spec;
   protected boolean group;

   public HostAccountSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostAccountSpec var1) {
      this.spec = var1;
   }

   public boolean isGroup() {
      return this.group;
   }

   public void setGroup(boolean var1) {
      this.group = var1;
   }
}
