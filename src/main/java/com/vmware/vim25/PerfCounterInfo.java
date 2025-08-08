package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerfCounterInfo",
   propOrder = {"key", "nameInfo", "groupInfo", "unitInfo", "rollupType", "statsType", "level", "perDeviceLevel", "associatedCounterId"}
)
public class PerfCounterInfo extends DynamicData {
   protected int key;
   @XmlElement(
      required = true
   )
   protected ElementDescription nameInfo;
   @XmlElement(
      required = true
   )
   protected ElementDescription groupInfo;
   @XmlElement(
      required = true
   )
   protected ElementDescription unitInfo;
   @XmlElement(
      required = true
   )
   protected PerfSummaryType rollupType;
   @XmlElement(
      required = true
   )
   protected PerfStatsType statsType;
   protected Integer level;
   protected Integer perDeviceLevel;
   @XmlElement(
      type = Integer.class
   )
   protected List<Integer> associatedCounterId;

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public ElementDescription getNameInfo() {
      return this.nameInfo;
   }

   public void setNameInfo(ElementDescription var1) {
      this.nameInfo = var1;
   }

   public ElementDescription getGroupInfo() {
      return this.groupInfo;
   }

   public void setGroupInfo(ElementDescription var1) {
      this.groupInfo = var1;
   }

   public ElementDescription getUnitInfo() {
      return this.unitInfo;
   }

   public void setUnitInfo(ElementDescription var1) {
      this.unitInfo = var1;
   }

   public PerfSummaryType getRollupType() {
      return this.rollupType;
   }

   public void setRollupType(PerfSummaryType var1) {
      this.rollupType = var1;
   }

   public PerfStatsType getStatsType() {
      return this.statsType;
   }

   public void setStatsType(PerfStatsType var1) {
      this.statsType = var1;
   }

   public Integer getLevel() {
      return this.level;
   }

   public void setLevel(Integer var1) {
      this.level = var1;
   }

   public Integer getPerDeviceLevel() {
      return this.perDeviceLevel;
   }

   public void setPerDeviceLevel(Integer var1) {
      this.perDeviceLevel = var1;
   }

   public List<Integer> getAssociatedCounterId() {
      if (this.associatedCounterId == null) {
         this.associatedCounterId = new ArrayList();
      }

      return this.associatedCounterId;
   }
}
