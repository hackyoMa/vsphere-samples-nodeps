package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AccountUpdatedEvent",
   propOrder = {"spec", "group", "prevDescription"}
)
public class AccountUpdatedEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected HostAccountSpec spec;
   protected boolean group;
   protected String prevDescription;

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

   public String getPrevDescription() {
      return this.prevDescription;
   }

   public void setPrevDescription(String var1) {
      this.prevDescription = var1;
   }
}
