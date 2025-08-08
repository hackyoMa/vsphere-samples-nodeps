package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfFile",
   propOrder = {"deviceId", "path", "compressionMethod", "chunkSize", "size", "capacity", "populatedSize"}
)
public class OvfFile extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String deviceId;
   @XmlElement(
      required = true
   )
   protected String path;
   protected String compressionMethod;
   protected Long chunkSize;
   protected long size;
   protected Long capacity;
   protected Long populatedSize;

   public String getDeviceId() {
      return this.deviceId;
   }

   public void setDeviceId(String var1) {
      this.deviceId = var1;
   }

   public String getPath() {
      return this.path;
   }

   public void setPath(String var1) {
      this.path = var1;
   }

   public String getCompressionMethod() {
      return this.compressionMethod;
   }

   public void setCompressionMethod(String var1) {
      this.compressionMethod = var1;
   }

   public Long getChunkSize() {
      return this.chunkSize;
   }

   public void setChunkSize(Long var1) {
      this.chunkSize = var1;
   }

   public long getSize() {
      return this.size;
   }

   public void setSize(long var1) {
      this.size = var1;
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
