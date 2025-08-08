package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsHostStatusUpdated",
   propOrder = {"hostMember", "oldStatus", "newStatus", "oldStatusDetail", "newStatusDetail"}
)
public class DvsHostStatusUpdated extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected HostEventArgument hostMember;
   protected String oldStatus;
   protected String newStatus;
   protected String oldStatusDetail;
   protected String newStatusDetail;

   public HostEventArgument getHostMember() {
      return this.hostMember;
   }

   public void setHostMember(HostEventArgument var1) {
      this.hostMember = var1;
   }

   public String getOldStatus() {
      return this.oldStatus;
   }

   public void setOldStatus(String var1) {
      this.oldStatus = var1;
   }

   public String getNewStatus() {
      return this.newStatus;
   }

   public void setNewStatus(String var1) {
      this.newStatus = var1;
   }

   public String getOldStatusDetail() {
      return this.oldStatusDetail;
   }

   public void setOldStatusDetail(String var1) {
      this.oldStatusDetail = var1;
   }

   public String getNewStatusDetail() {
      return this.newStatusDetail;
   }

   public void setNewStatusDetail(String var1) {
      this.newStatusDetail = var1;
   }
}
