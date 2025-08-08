package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineRelocateSpecDiskLocator",
   propOrder = {"diskId", "datastore", "diskMoveType", "diskBackingInfo", "profile"}
)
public class VirtualMachineRelocateSpecDiskLocator extends DynamicData {
   protected int diskId;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   protected String diskMoveType;
   protected VirtualDeviceBackingInfo diskBackingInfo;
   protected List<VirtualMachineProfileSpec> profile;

   public int getDiskId() {
      return this.diskId;
   }

   public void setDiskId(int var1) {
      this.diskId = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public String getDiskMoveType() {
      return this.diskMoveType;
   }

   public void setDiskMoveType(String var1) {
      this.diskMoveType = var1;
   }

   public VirtualDeviceBackingInfo getDiskBackingInfo() {
      return this.diskBackingInfo;
   }

   public void setDiskBackingInfo(VirtualDeviceBackingInfo var1) {
      this.diskBackingInfo = var1;
   }

   public List<VirtualMachineProfileSpec> getProfile() {
      if (this.profile == null) {
         this.profile = new ArrayList();
      }

      return this.profile;
   }
}
