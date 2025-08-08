package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfFileItem",
   propOrder = {"deviceId", "path", "compressionMethod", "chunkSize", "size", "cimType", "create"}
)
public class OvfFileItem extends DynamicData {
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
   protected Long size;
   protected int cimType;
   protected boolean create;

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

   public Long getSize() {
      return this.size;
   }

   public void setSize(Long var1) {
      this.size = var1;
   }

   public int getCimType() {
      return this.cimType;
   }

   public void setCimType(int var1) {
      this.cimType = var1;
   }

   public boolean isCreate() {
      return this.create;
   }

   public void setCreate(boolean var1) {
      this.create = var1;
   }
}
