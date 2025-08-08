package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HttpNfcLeaseManifestEntry",
   propOrder = {"key", "sha1", "checksum", "checksumType", "size", "disk", "capacity", "populatedSize"}
)
public class HttpNfcLeaseManifestEntry extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String sha1;
   protected String checksum;
   protected String checksumType;
   protected long size;
   protected boolean disk;
   protected Long capacity;
   protected Long populatedSize;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getSha1() {
      return this.sha1;
   }

   public void setSha1(String var1) {
      this.sha1 = var1;
   }

   public String getChecksum() {
      return this.checksum;
   }

   public void setChecksum(String var1) {
      this.checksum = var1;
   }

   public String getChecksumType() {
      return this.checksumType;
   }

   public void setChecksumType(String var1) {
      this.checksumType = var1;
   }

   public long getSize() {
      return this.size;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public boolean isDisk() {
      return this.disk;
   }

   public void setDisk(boolean var1) {
      this.disk = var1;
   }

   public Long getCapacity() {
      return this.capacity;
   }

   public void setCapacity(Long var1) {
      this.capacity = var1;
   }

   public Long getPopulatedSize() {
      return this.populatedSize;
   }

   public void setPopulatedSize(Long var1) {
      this.populatedSize = var1;
   }
}
