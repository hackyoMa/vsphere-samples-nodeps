package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmCloneFailedEvent",
   propOrder = {"destFolder", "destName", "destHost", "reason"}
)
public class VmCloneFailedEvent extends VmCloneEvent {
   @XmlElement(
      required = true
   )
   protected FolderEventArgument destFolder;
   @XmlElement(
      required = true
   )
   protected String destName;
   @XmlElement(
      required = true
   )
   protected HostEventArgument destHost;
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault reason;

   public FolderEventArgument getDestFolder() {
      return this.destFolder;
   }

   public void setDestFolder(FolderEventArgument var1) {
      this.destFolder = var1;
   }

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

   public LocalizedMethodFault getReason() {
      return this.reason;
   }

   public void setReason(LocalizedMethodFault var1) {
      this.reason = var1;
   }
}
