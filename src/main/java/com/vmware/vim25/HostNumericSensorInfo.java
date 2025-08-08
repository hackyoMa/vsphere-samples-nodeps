package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNumericSensorInfo",
   propOrder = {"name", "healthState", "currentReading", "unitModifier", "baseUnits", "rateUnits", "sensorType", "id", "timeStamp"}
)
public class HostNumericSensorInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected ElementDescription healthState;
   protected long currentReading;
   protected int unitModifier;
   @XmlElement(
      required = true
   )
   protected String baseUnits;
   protected String rateUnits;
   @XmlElement(
      required = true
   )
   protected String sensorType;
   protected String id;
   protected String timeStamp;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ElementDescription getHealthState() {
      return this.healthState;
   }

   public void setHealthState(ElementDescription var1) {
      this.healthState = var1;
   }

   public long getCurrentReading() {
      return this.currentReading;
   }

   public void setCurrentReading(long var1) {
      this.currentReading = var1;
   }

   public int getUnitModifier() {
      return this.unitModifier;
   }

   public void setUnitModifier(int var1) {
      this.unitModifier = var1;
   }

   public String getBaseUnits() {
      return this.baseUnits;
   }

   public void setBaseUnits(String var1) {
      this.baseUnits = var1;
   }

   public String getRateUnits() {
      return this.rateUnits;
   }

   public void setRateUnits(String var1) {
      this.rateUnits = var1;
   }

   public String getSensorType() {
      return this.sensorType;
   }

   public void setSensorType(String var1) {
      this.sensorType = var1;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getTimeStamp() {
      return this.timeStamp;
   }

   public void setTimeStamp(String var1) {
      this.timeStamp = var1;
   }
}
