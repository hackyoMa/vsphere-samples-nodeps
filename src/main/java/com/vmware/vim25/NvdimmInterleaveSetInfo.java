package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NvdimmInterleaveSetInfo",
   propOrder = {"setId", "rangeType", "baseAddress", "size", "availableSize", "deviceList", "state"}
)
public class NvdimmInterleaveSetInfo extends DynamicData {
   protected int setId;
   @XmlElement(
      required = true
   )
   protected String rangeType;
   protected long baseAddress;
   protected long size;
   protected long availableSize;
   @XmlElement(
      type = Integer.class
   )
   protected List<Integer> deviceList;
   @XmlElement(
      required = true
   )
   protected String state;

   public int getSetId() {
      return this.setId;
   }

   public void setSetId(int var1) {
      this.setId = var1;
   }

   public String getRangeType() {
      return this.rangeType;
   }

   public void setRangeType(String var1) {
      this.rangeType = var1;
   }

   public long getBaseAddress() {
      return this.baseAddress;
   }

   public void setBaseAddress(long var1) {
      this.baseAddress = var1;
   }

   public long getSize() {
      return this.size;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public long getAvailableSize() {
      return this.availableSize;
   }

   public void setAvailableSize(long var1) {
      this.availableSize = var1;
   }

   public List<Integer> getDeviceList() {
      if (this.deviceList == null) {
         this.deviceList = new ArrayList();
      }

      return this.deviceList;
   }

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }
}
