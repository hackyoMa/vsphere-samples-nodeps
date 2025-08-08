package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineSnapshotTree",
   propOrder = {"snapshot", "vm", "name", "description", "id", "createTime", "state", "quiesced", "backupManifest", "childSnapshotList", "replaySupported"}
)
public class VirtualMachineSnapshotTree extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference snapshot;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String description;
   protected Integer id;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar createTime;
   @XmlElement(
      required = true
   )
   protected VirtualMachinePowerState state;
   protected boolean quiesced;
   protected String backupManifest;
   protected List<VirtualMachineSnapshotTree> childSnapshotList;
   protected Boolean replaySupported;

   public ManagedObjectReference getSnapshot() {
      return this.snapshot;
   }

   public void setSnapshot(ManagedObjectReference var1) {
      this.snapshot = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public Integer getId() {
      return this.id;
   }

   public void setId(Integer var1) {
      this.id = var1;
   }

   public XMLGregorianCalendar getCreateTime() {
      return this.createTime;
   }

   public void setCreateTime(XMLGregorianCalendar var1) {
      this.createTime = var1;
   }

   public VirtualMachinePowerState getState() {
      return this.state;
   }

   public void setState(VirtualMachinePowerState var1) {
      this.state = var1;
   }

   public boolean isQuiesced() {
      return this.quiesced;
   }

   public void setQuiesced(boolean var1) {
      this.quiesced = var1;
   }

   public String getBackupManifest() {
      return this.backupManifest;
   }

   public void setBackupManifest(String var1) {
      this.backupManifest = var1;
   }

   public List<VirtualMachineSnapshotTree> getChildSnapshotList() {
      if (this.childSnapshotList == null) {
         this.childSnapshotList = new ArrayList();
      }

      return this.childSnapshotList;
   }

   public Boolean isReplaySupported() {
      return this.replaySupported;
   }

   public void setReplaySupported(Boolean var1) {
      this.replaySupported = var1;
   }
}
