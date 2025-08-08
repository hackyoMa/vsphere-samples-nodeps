package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsHostLeftEvent",
   propOrder = {"hostLeft"}
)
public class DvsHostLeftEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected HostEventArgument hostLeft;

   public HostEventArgument getHostLeft() {
      return this.hostLeft;
   }

   public void setHostLeft(HostEventArgument var1) {
      this.hostLeft = var1;
   }
}
