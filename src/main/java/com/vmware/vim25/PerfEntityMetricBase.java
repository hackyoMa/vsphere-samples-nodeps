package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerfEntityMetricBase",
   propOrder = {"entity"}
)
@XmlSeeAlso({PerfEntityMetricCSV.class, PerfEntityMetric.class})
public class PerfEntityMetricBase extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }
}
