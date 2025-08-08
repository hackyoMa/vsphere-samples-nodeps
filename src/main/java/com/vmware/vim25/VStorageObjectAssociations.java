package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VStorageObjectAssociations",
   propOrder = {"id", "vmDiskAssociations", "fault"}
)
public class VStorageObjectAssociations extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ID id;
   protected List<VStorageObjectAssociationsVmDiskAssociations> vmDiskAssociations;
   protected LocalizedMethodFault fault;

   public ID getId() {
      return this.id;
   }

   public void setId(ID var1) {
      this.id = var1;
   }

   public List<VStorageObjectAssociationsVmDiskAssociations> getVmDiskAssociations() {
      if (this.vmDiskAssociations == null) {
         this.vmDiskAssociations = new ArrayList();
      }

      return this.vmDiskAssociations;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
