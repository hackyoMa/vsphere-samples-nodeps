package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostUnresolvedVmfsVolume",
   propOrder = {"extent", "vmfsLabel", "vmfsUuid", "totalBlocks", "resolveStatus"}
)
public class HostUnresolvedVmfsVolume extends DynamicData {
   @XmlElement(
      required = true
   )
   protected List<HostUnresolvedVmfsExtent> extent;
   @XmlElement(
      required = true
   )
   protected String vmfsLabel;
   @XmlElement(
      required = true
   )
   protected String vmfsUuid;
   protected int totalBlocks;
   @XmlElement(
      required = true
   )
   protected HostUnresolvedVmfsVolumeResolveStatus resolveStatus;

   public List<HostUnresolvedVmfsExtent> getExtent() {
      if (this.extent == null) {
         this.extent = new ArrayList();
      }

      return this.extent;
   }

   public String getVmfsLabel() {
      return this.vmfsLabel;
   }

   public void setVmfsLabel(String var1) {
      this.vmfsLabel = var1;
   }

   public String getVmfsUuid() {
      return this.vmfsUuid;
   }

   public void setVmfsUuid(String var1) {
      this.vmfsUuid = var1;
   }

   public int getTotalBlocks() {
      return this.totalBlocks;
   }

   public void setTotalBlocks(int var1) {
      this.totalBlocks = var1;
   }

   public HostUnresolvedVmfsVolumeResolveStatus getResolveStatus() {
      return this.resolveStatus;
   }

   public void setResolveStatus(HostUnresolvedVmfsVolumeResolveStatus var1) {
      this.resolveStatus = var1;
   }
}
