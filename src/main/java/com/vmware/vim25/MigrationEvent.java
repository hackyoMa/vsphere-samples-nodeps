package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MigrationEvent",
   propOrder = {"fault"}
)
@XmlSeeAlso({MigrationErrorEvent.class, MigrationHostErrorEvent.class, MigrationResourceWarningEvent.class, MigrationResourceErrorEvent.class, MigrationHostWarningEvent.class, MigrationWarningEvent.class})
public class MigrationEvent extends VmEvent {
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault fault;

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
