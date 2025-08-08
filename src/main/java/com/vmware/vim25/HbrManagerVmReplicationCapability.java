package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HbrManagerVmReplicationCapability",
   propOrder = {"vm", "supportedQuiesceMode", "compressionSupported", "maxSupportedSourceDiskCapacity", "minRpo", "fault"}
)
public class HbrManagerVmReplicationCapability extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected String supportedQuiesceMode;
   protected boolean compressionSupported;
   protected long maxSupportedSourceDiskCapacity;
   protected Long minRpo;
   protected LocalizedMethodFault fault;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public String getSupportedQuiesceMode() {
      return this.supportedQuiesceMode;
   }

   public void setSupportedQuiesceMode(String var1) {
      this.supportedQuiesceMode = var1;
   }

   public boolean isCompressionSupported() {
      return this.compressionSupported;
   }

   public void setCompressionSupported(boolean var1) {
      this.compressionSupported = var1;
   }

   public long getMaxSupportedSourceDiskCapacity() {
      return this.maxSupportedSourceDiskCapacity;
   }

   public void setMaxSupportedSourceDiskCapacity(long var1) {
      this.maxSupportedSourceDiskCapacity = var1;
   }

   public Long getMinRpo() {
      return this.minRpo;
   }

   public void setMinRpo(Long var1) {
      this.minRpo = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
