package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerfInterval",
   propOrder = {"key", "samplingPeriod", "name", "length", "level", "enabled"}
)
public class PerfInterval extends DynamicData {
   protected int key;
   protected int samplingPeriod;
   @XmlElement(
      required = true
   )
   protected String name;
   protected int length;
   protected Integer level;
   protected boolean enabled;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public int getSamplingPeriod() {
      return this.samplingPeriod;
   }

   public void setSamplingPeriod(int var1) {
      this.samplingPeriod = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getLength() {
      return this.length;
   }

   public void setLength(int var1) {
      this.length = var1;
   }

   public Integer getLevel() {
      return this.level;
   }

   public void setLevel(Integer var1) {
      this.level = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }
}
