package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineSnapshotInfo",
   propOrder = {"currentSnapshot", "rootSnapshotList"}
)
public class VirtualMachineSnapshotInfo extends DynamicData {
   protected ManagedObjectReference currentSnapshot;
   @XmlElement(
      required = true
   )
   protected List<VirtualMachineSnapshotTree> rootSnapshotList;

   public ManagedObjectReference getCurrentSnapshot() {
      return this.currentSnapshot;
   }

   public void setCurrentSnapshot(ManagedObjectReference var1) {
      this.currentSnapshot = var1;
   }

   public List<VirtualMachineSnapshotTree> getRootSnapshotList() {
      if (this.rootSnapshotList == null) {
         this.rootSnapshotList = new ArrayList();
      }

      return this.rootSnapshotList;
   }
}
