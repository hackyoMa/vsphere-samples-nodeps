package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NvdimmNamespaceInfo",
   propOrder = {"uuid", "friendlyName", "blockSize", "blockCount", "type", "namespaceHealthStatus", "locationID", "state"}
)
public class NvdimmNamespaceInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String uuid;
   @XmlElement(
      required = true
   )
   protected String friendlyName;
   protected long blockSize;
   protected long blockCount;
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected String namespaceHealthStatus;
   protected int locationID;
   @XmlElement(
      required = true
   )
   protected String state;

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public String getFriendlyName() {
      return this.friendlyName;
   }

   public void setFriendlyName(String var1) {
      this.friendlyName = var1;
   }

   public long getBlockSize() {
      return this.blockSize;
   }

   public void setBlockSize(long var1) {
      this.blockSize = var1;
   }

   public long getBlockCount() {
      return this.blockCount;
   }

   public void setBlockCount(long var1) {
      this.blockCount = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getNamespaceHealthStatus() {
      return this.namespaceHealthStatus;
   }

   public void setNamespaceHealthStatus(String var1) {
      this.namespaceHealthStatus = var1;
   }

   public int getLocationID() {
      return this.locationID;
   }

   public void setLocationID(int var1) {
      this.locationID = var1;
   }

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }
}
