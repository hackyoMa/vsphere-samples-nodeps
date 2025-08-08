package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMwareIpfixConfig",
   propOrder = {"collectorIpAddress", "collectorPort", "observationDomainId", "activeFlowTimeout", "idleFlowTimeout", "samplingRate", "internalFlowsOnly"}
)
public class VMwareIpfixConfig extends DynamicData {
   protected String collectorIpAddress;
   protected Integer collectorPort;
   protected Long observationDomainId;
   protected int activeFlowTimeout;
   protected int idleFlowTimeout;
   protected int samplingRate;
   protected boolean internalFlowsOnly;

   public String getCollectorIpAddress() {
      return this.collectorIpAddress;
   }

   public void setCollectorIpAddress(String var1) {
      this.collectorIpAddress = var1;
   }

   public Integer getCollectorPort() {
      return this.collectorPort;
   }

   public void setCollectorPort(Integer var1) {
      this.collectorPort = var1;
   }

   public Long getObservationDomainId() {
      return this.observationDomainId;
   }

   public void setObservationDomainId(Long var1) {
      this.observationDomainId = var1;
   }

   public int getActiveFlowTimeout() {
      return this.activeFlowTimeout;
   }

   public void setActiveFlowTimeout(int var1) {
      this.activeFlowTimeout = var1;
   }

   public int getIdleFlowTimeout() {
      return this.idleFlowTimeout;
   }

   public void setIdleFlowTimeout(int var1) {
      this.idleFlowTimeout = var1;
   }

   public int getSamplingRate() {
      return this.samplingRate;
   }

   public void setSamplingRate(int var1) {
      this.samplingRate = var1;
   }

   public boolean isInternalFlowsOnly() {
      return this.internalFlowsOnly;
   }

   public void setInternalFlowsOnly(boolean var1) {
      this.internalFlowsOnly = var1;
   }
}
