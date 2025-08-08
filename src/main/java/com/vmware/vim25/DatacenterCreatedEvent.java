package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatacenterCreatedEvent",
   propOrder = {"parent"}
)
public class DatacenterCreatedEvent extends DatacenterEvent {
   @XmlElement(
      required = true
   )
   protected FolderEventArgument parent;

   public FolderEventArgument getParent() {
      return this.parent;
   }

   public void setParent(FolderEventArgument var1) {
      this.parent = var1;
   }
}
