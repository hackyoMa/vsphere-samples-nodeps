package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterHostPowerAction",
   propOrder = {"operationType", "powerConsumptionWatt", "cpuCapacityMHz", "memCapacityMB"}
)
public class ClusterHostPowerAction extends ClusterAction {
   @XmlElement(
      required = true
   )
   protected HostPowerOperationType operationType;
   protected Integer powerConsumptionWatt;
   protected Integer cpuCapacityMHz;
   protected Integer memCapacityMB;

   public HostPowerOperationType getOperationType() {
      return this.operationType;
   }

   public void setOperationType(HostPowerOperationType var1) {
      this.operationType = var1;
   }

   public Integer getPowerConsumptionWatt() {
      return this.powerConsumptionWatt;
   }

   public void setPowerConsumptionWatt(Integer var1) {
      this.powerConsumptionWatt = var1;
   }

   public Integer getCpuCapacityMHz() {
      return this.cpuCapacityMHz;
   }

   public void setCpuCapacityMHz(Integer var1) {
      this.cpuCapacityMHz = var1;
   }

   public Integer getMemCapacityMB() {
      return this.memCapacityMB;
   }

   public void setMemCapacityMB(Integer var1) {
      this.memCapacityMB = var1;
   }
}
