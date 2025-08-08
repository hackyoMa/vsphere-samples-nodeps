package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MetricAlarmExpression",
   propOrder = {"operator", "type", "metric", "yellow", "yellowInterval", "red", "redInterval"}
)
public class MetricAlarmExpression extends AlarmExpression {
   @XmlElement(
      required = true
   )
   protected MetricAlarmOperator operator;
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected PerfMetricId metric;
   protected Integer yellow;
   protected Integer yellowInterval;
   protected Integer red;
   protected Integer redInterval;

   public MetricAlarmOperator getOperator() {
      return this.operator;
   }

   public void setOperator(MetricAlarmOperator var1) {
      this.operator = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public PerfMetricId getMetric() {
      return this.metric;
   }

   public void setMetric(PerfMetricId var1) {
      this.metric = var1;
   }

   public Integer getYellow() {
      return this.yellow;
   }

   public void setYellow(Integer var1) {
      this.yellow = var1;
   }

   public Integer getYellowInterval() {
      return this.yellowInterval;
   }

   public void setYellowInterval(Integer var1) {
      this.yellowInterval = var1;
   }

   public Integer getRed() {
      return this.red;
   }

   public void setRed(Integer var1) {
      this.red = var1;
   }

   public Integer getRedInterval() {
      return this.redInterval;
   }

   public void setRedInterval(Integer var1) {
      this.redInterval = var1;
   }
}
