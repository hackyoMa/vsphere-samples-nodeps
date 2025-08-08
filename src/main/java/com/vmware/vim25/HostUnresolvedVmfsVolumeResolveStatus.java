package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostUnresolvedVmfsVolumeResolveStatus",
   propOrder = {"resolvable", "incompleteExtents", "multipleCopies"}
)
public class HostUnresolvedVmfsVolumeResolveStatus extends DynamicData {
   protected boolean resolvable;
   protected Boolean incompleteExtents;
   protected Boolean multipleCopies;

   public boolean isResolvable() {
      return this.resolvable;
   }

   public void setResolvable(boolean var1) {
      this.resolvable = var1;
   }

   public Boolean isIncompleteExtents() {
      return this.incompleteExtents;
   }

   public void setIncompleteExtents(Boolean var1) {
      this.incompleteExtents = var1;
   }

   public Boolean isMultipleCopies() {
      return this.multipleCopies;
   }

   public void setMultipleCopies(Boolean var1) {
      this.multipleCopies = var1;
   }
}
