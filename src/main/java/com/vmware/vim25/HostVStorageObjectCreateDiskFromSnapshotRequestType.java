package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVStorageObjectCreateDiskFromSnapshotRequestType",
   propOrder = {"_this", "id", "datastore", "snapshotId", "name", "profile", "crypto", "path"}
)
public class HostVStorageObjectCreateDiskFromSnapshotRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ID id;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   @XmlElement(
      required = true
   )
   protected ID snapshotId;
   @XmlElement(
      required = true
   )
   protected String name;
   protected List<VirtualMachineProfileSpec> profile;
   protected CryptoSpec crypto;
   protected String path;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ID getId() {
      return this.id;
   }

   public void setId(ID var1) {
      this.id = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public ID getSnapshotId() {
      return this.snapshotId;
   }

   public void setSnapshotId(ID var1) {
      this.snapshotId = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public List<VirtualMachineProfileSpec> getProfile() {
      if (this.profile == null) {
         this.profile = new ArrayList();
      }

      return this.profile;
   }

   public CryptoSpec getCrypto() {
      return this.crypto;
   }

   public void setCrypto(CryptoSpec var1) {
      this.crypto = var1;
   }

   public String getPath() {
      return this.path;
   }

   public void setPath(String var1) {
      this.path = var1;
   }
}
