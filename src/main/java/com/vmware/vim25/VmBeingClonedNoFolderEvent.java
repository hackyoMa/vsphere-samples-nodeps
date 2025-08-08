package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmBeingClonedNoFolderEvent",
   propOrder = {"destName", "destHost"}
)
public class VmBeingClonedNoFolderEvent extends VmCloneEvent {
   @XmlElement(
      required = true
   )
   protected String destName;
   @XmlElement(
      required = true
   )
   protected HostEventArgument destHost;

   public String getDestName() {
      return this.destName;
   }

   public void setDestName(String var1) {
      this.destName = var1;
   }

   public HostEventArgument getDestHost() {
      return this.destHost;
   }

   public void setDestHost(HostEventArgument var1) {
      this.destHost = var1;
   }
}
