package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineRelocateSpec",
   propOrder = {"service", "folder", "datastore", "diskMoveType", "pool", "host", "disk", "transform", "deviceChange", "profile"}
)
public class VirtualMachineRelocateSpec extends DynamicData {
   protected ServiceLocator service;
   protected ManagedObjectReference folder;
   protected ManagedObjectReference datastore;
   protected String diskMoveType;
   protected ManagedObjectReference pool;
   protected ManagedObjectReference host;
   protected List<VirtualMachineRelocateSpecDiskLocator> disk;
   protected VirtualMachineRelocateTransformation transform;
   protected List<VirtualDeviceConfigSpec> deviceChange;
   protected List<VirtualMachineProfileSpec> profile;

   public ServiceLocator getService() {
      return this.service;
   }

   public void setService(ServiceLocator var1) {
      this.service = var1;
   }

   public ManagedObjectReference getFolder() {
      return this.folder;
   }

   public void setFolder(ManagedObjectReference var1) {
      this.folder = var1;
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

   public ManagedObjectReference getPool() {
      return this.pool;
   }

   public void setPool(ManagedObjectReference var1) {
      this.pool = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public List<VirtualMachineRelocateSpecDiskLocator> getDisk() {
      if (this.disk == null) {
         this.disk = new ArrayList();
      }

      return this.disk;
   }

   public VirtualMachineRelocateTransformation getTransform() {
      return this.transform;
   }

   public void setTransform(VirtualMachineRelocateTransformation var1) {
      this.transform = var1;
   }

   public List<VirtualDeviceConfigSpec> getDeviceChange() {
      if (this.deviceChange == null) {
         this.deviceChange = new ArrayList();
      }

      return this.deviceChange;
   }

   public List<VirtualMachineProfileSpec> getProfile() {
      if (this.profile == null) {
         this.profile = new ArrayList();
      }

      return this.profile;
   }
}
