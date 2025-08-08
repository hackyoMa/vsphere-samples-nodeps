package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryChangedDiskAreasRequestType",
   propOrder = {"_this", "snapshot", "deviceKey", "startOffset", "changeId"}
)
public class QueryChangedDiskAreasRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference snapshot;
   protected int deviceKey;
   protected long startOffset;
   @XmlElement(
      required = true
   )
   protected String changeId;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getSnapshot() {
      return this.snapshot;
   }

   public void setSnapshot(ManagedObjectReference var1) {
      this.snapshot = var1;
   }

   public int getDeviceKey() {
      return this.deviceKey;
   }

   public void setDeviceKey(int var1) {
      this.deviceKey = var1;
   }

   public long getStartOffset() {
      return this.startOffset;
   }

   public void setStartOffset(long var1) {
      this.startOffset = var1;
   }

   public String getChangeId() {
      return this.changeId;
   }

   public void setChangeId(String var1) {
      this.changeId = var1;
   }
}
