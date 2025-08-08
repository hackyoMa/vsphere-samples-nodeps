package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NvdimmNamespaceCreateSpec",
   propOrder = {"friendlyName", "blockSize", "blockCount", "type", "locationID"}
)
public class NvdimmNamespaceCreateSpec extends DynamicData {
   protected String friendlyName;
   protected long blockSize;
   protected long blockCount;
   @XmlElement(
      required = true
   )
   protected String type;
   protected int locationID;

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

   public int getLocationID() {
      return this.locationID;
   }

   public void setLocationID(int var1) {
      this.locationID = var1;
   }
}
