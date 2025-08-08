package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineFileLayoutExFileInfo",
   propOrder = {"key", "name", "type", "size", "uniqueSize", "backingObjectId", "accessible"}
)
public class VirtualMachineFileLayoutExFileInfo extends DynamicData {
   protected int key;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String type;
   protected long size;
   protected Long uniqueSize;
   protected String backingObjectId;
   protected Boolean accessible;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public long getSize() {
      return this.size;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public Long getUniqueSize() {
      return this.uniqueSize;
   }

   public void setUniqueSize(Long var1) {
      this.uniqueSize = var1;
   }

   public String getBackingObjectId() {
      return this.backingObjectId;
   }

   public void setBackingObjectId(String var1) {
      this.backingObjectId = var1;
   }

   public Boolean isAccessible() {
      return this.accessible;
   }

   public void setAccessible(Boolean var1) {
      this.accessible = var1;
   }
}
