package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineFileLayoutExSnapshotLayout",
   propOrder = {"key", "dataKey", "memoryKey", "disk"}
)
public class VirtualMachineFileLayoutExSnapshotLayout extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference key;
   protected int dataKey;
   protected Integer memoryKey;
   protected List<VirtualMachineFileLayoutExDiskLayout> disk;

   public ManagedObjectReference getKey() {
      return this.key;
   }

   public void setKey(ManagedObjectReference var1) {
      this.key = var1;
   }

   public int getDataKey() {
      return this.dataKey;
   }

   public void setDataKey(int var1) {
      this.dataKey = var1;
   }

   public Integer getMemoryKey() {
      return this.memoryKey;
   }

   public void setMemoryKey(Integer var1) {
      this.memoryKey = var1;
   }

   public List<VirtualMachineFileLayoutExDiskLayout> getDisk() {
      if (this.disk == null) {
         this.disk = new ArrayList();
      }

      return this.disk;
   }
}
