package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostWwnConflictEvent",
   propOrder = {"conflictedVms", "conflictedHosts", "wwn"}
)
public class HostWwnConflictEvent extends HostEvent {
   protected List<VmEventArgument> conflictedVms;
   protected List<HostEventArgument> conflictedHosts;
   protected long wwn;

   public List<VmEventArgument> getConflictedVms() {
      if (this.conflictedVms == null) {
         this.conflictedVms = new ArrayList();
      }

      return this.conflictedVms;
   }

   public List<HostEventArgument> getConflictedHosts() {
      if (this.conflictedHosts == null) {
         this.conflictedHosts = new ArrayList();
      }

      return this.conflictedHosts;
   }

   public long getWwn() {
      return this.wwn;
   }

   public void setWwn(long var1) {
      this.wwn = var1;
   }
}
