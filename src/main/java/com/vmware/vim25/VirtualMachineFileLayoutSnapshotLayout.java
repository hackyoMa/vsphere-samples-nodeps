package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineFileLayoutSnapshotLayout",
   propOrder = {"key", "snapshotFile"}
)
public class VirtualMachineFileLayoutSnapshotLayout extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference key;
   @XmlElement(
      required = true
   )
   protected List<String> snapshotFile;

   public ManagedObjectReference getKey() {
      return this.key;
   }

   public void setKey(ManagedObjectReference var1) {
      this.key = var1;
   }

   public List<String> getSnapshotFile() {
      if (this.snapshotFile == null) {
         this.snapshotFile = new ArrayList();
      }

      return this.snapshotFile;
   }
}
