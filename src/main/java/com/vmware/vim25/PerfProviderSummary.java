package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerfProviderSummary",
   propOrder = {"entity", "currentSupported", "summarySupported", "refreshRate"}
)
public class PerfProviderSummary extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   protected boolean currentSupported;
   protected boolean summarySupported;
   protected Integer refreshRate;

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public boolean isCurrentSupported() {
      return this.currentSupported;
   }

   public void setCurrentSupported(boolean var1) {
      this.currentSupported = var1;
   }

   public boolean isSummarySupported() {
      return this.summarySupported;
   }

   public void setSummarySupported(boolean var1) {
      this.summarySupported = var1;
   }

   public Integer getRefreshRate() {
      return this.refreshRate;
   }

   public void setRefreshRate(Integer var1) {
      this.refreshRate = var1;
   }
}
