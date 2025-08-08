package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPlugStoreTopologyPath",
   propOrder = {"key", "name", "channelNumber", "targetNumber", "lunNumber", "adapter", "target", "device"}
)
public class HostPlugStoreTopologyPath extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String name;
   protected Integer channelNumber;
   protected Integer targetNumber;
   protected Integer lunNumber;
   protected String adapter;
   protected String target;
   protected String device;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public Integer getChannelNumber() {
      return this.channelNumber;
   }

   public void setChannelNumber(Integer var1) {
      this.channelNumber = var1;
   }

   public Integer getTargetNumber() {
      return this.targetNumber;
   }

   public void setTargetNumber(Integer var1) {
      this.targetNumber = var1;
   }

   public Integer getLunNumber() {
      return this.lunNumber;
   }

   public void setLunNumber(Integer var1) {
      this.lunNumber = var1;
   }

   public String getAdapter() {
      return this.adapter;
   }

   public void setAdapter(String var1) {
      this.adapter = var1;
   }

   public String getTarget() {
      return this.target;
   }

   public void setTarget(String var1) {
      this.target = var1;
   }

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }
}
