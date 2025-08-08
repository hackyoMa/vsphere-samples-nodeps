package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReplicationVmProgressInfo",
   propOrder = {"progress", "bytesTransferred", "bytesToTransfer", "checksumTotalBytes", "checksumComparedBytes"}
)
public class ReplicationVmProgressInfo extends DynamicData {
   protected int progress;
   protected long bytesTransferred;
   protected long bytesToTransfer;
   protected Long checksumTotalBytes;
   protected Long checksumComparedBytes;

   public int getProgress() {
      return this.progress;
   }

   public void setProgress(int var1) {
      this.progress = var1;
   }

   public long getBytesTransferred() {
      return this.bytesTransferred;
   }

   public void setBytesTransferred(long var1) {
      this.bytesTransferred = var1;
   }

   public long getBytesToTransfer() {
      return this.bytesToTransfer;
   }

   public void setBytesToTransfer(long var1) {
      this.bytesToTransfer = var1;
   }

   public Long getChecksumTotalBytes() {
      return this.checksumTotalBytes;
   }

   public void setChecksumTotalBytes(Long var1) {
      this.checksumTotalBytes = var1;
   }

   public Long getChecksumComparedBytes() {
      return this.checksumComparedBytes;
   }

   public void setChecksumComparedBytes(Long var1) {
      this.checksumComparedBytes = var1;
   }
}
