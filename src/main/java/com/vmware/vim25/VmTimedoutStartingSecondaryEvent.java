package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmTimedoutStartingSecondaryEvent",
   propOrder = {"timeout"}
)
public class VmTimedoutStartingSecondaryEvent extends VmEvent {
   protected Long timeout;

   public Long getTimeout() {
      return this.timeout;
   }

   public void setTimeout(Long var1) {
      this.timeout = var1;
   }
}
