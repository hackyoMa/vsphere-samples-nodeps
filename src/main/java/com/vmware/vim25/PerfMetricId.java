package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerfMetricId",
   propOrder = {"counterId", "instance"}
)
public class PerfMetricId extends DynamicData {
   protected int counterId;
   @XmlElement(
      required = true
   )
   protected String instance;

   public int getCounterId() {
      return this.counterId;
   }

   public void setCounterId(int var1) {
      this.counterId = var1;
   }

   public String getInstance() {
      return this.instance;
   }

   public void setInstance(String var1) {
      this.instance = var1;
   }
}
