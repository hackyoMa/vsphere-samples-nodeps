package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NvdimmHealthInfo",
   propOrder = {"healthStatus", "healthInformation", "stateFlagInfo", "dimmTemperature", "dimmTemperatureThreshold", "spareBlocksPercentage", "spareBlockThreshold", "dimmLifespanPercentage", "esTemperature", "esTemperatureThreshold", "esLifespanPercentage"}
)
public class NvdimmHealthInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String healthStatus;
   @XmlElement(
      required = true
   )
   protected String healthInformation;
   protected List<String> stateFlagInfo;
   protected int dimmTemperature;
   protected int dimmTemperatureThreshold;
   protected int spareBlocksPercentage;
   protected int spareBlockThreshold;
   protected int dimmLifespanPercentage;
   protected Integer esTemperature;
   protected Integer esTemperatureThreshold;
   protected Integer esLifespanPercentage;

   public String getHealthStatus() {
      return this.healthStatus;
   }

   public void setHealthStatus(String var1) {
      this.healthStatus = var1;
   }

   public String getHealthInformation() {
      return this.healthInformation;
   }

   public void setHealthInformation(String var1) {
      this.healthInformation = var1;
   }

   public List<String> getStateFlagInfo() {
      if (this.stateFlagInfo == null) {
         this.stateFlagInfo = new ArrayList();
      }

      return this.stateFlagInfo;
   }

   public int getDimmTemperature() {
      return this.dimmTemperature;
   }

   public void setDimmTemperature(int var1) {
      this.dimmTemperature = var1;
   }

   public int getDimmTemperatureThreshold() {
      return this.dimmTemperatureThreshold;
   }

   public void setDimmTemperatureThreshold(int var1) {
      this.dimmTemperatureThreshold = var1;
   }

   public int getSpareBlocksPercentage() {
      return this.spareBlocksPercentage;
   }

   public void setSpareBlocksPercentage(int var1) {
      this.spareBlocksPercentage = var1;
   }

   public int getSpareBlockThreshold() {
      return this.spareBlockThreshold;
   }

   public void setSpareBlockThreshold(int var1) {
      this.spareBlockThreshold = var1;
   }

   public int getDimmLifespanPercentage() {
      return this.dimmLifespanPercentage;
   }

   public void setDimmLifespanPercentage(int var1) {
      this.dimmLifespanPercentage = var1;
   }

   public Integer getEsTemperature() {
      return this.esTemperature;
   }

   public void setEsTemperature(Integer var1) {
      this.esTemperature = var1;
   }

   public Integer getEsTemperatureThreshold() {
      return this.esTemperatureThreshold;
   }

   public void setEsTemperatureThreshold(Integer var1) {
      this.esTemperatureThreshold = var1;
   }

   public Integer getEsLifespanPercentage() {
      return this.esLifespanPercentage;
   }

   public void setEsLifespanPercentage(Integer var1) {
      this.esLifespanPercentage = var1;
   }
}
