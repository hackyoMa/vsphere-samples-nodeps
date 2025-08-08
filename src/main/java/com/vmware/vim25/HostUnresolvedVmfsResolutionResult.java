package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostUnresolvedVmfsResolutionResult",
   propOrder = {"spec", "vmfs", "fault"}
)
public class HostUnresolvedVmfsResolutionResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostUnresolvedVmfsResolutionSpec spec;
   protected HostVmfsVolume vmfs;
   protected LocalizedMethodFault fault;

   public HostUnresolvedVmfsResolutionSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostUnresolvedVmfsResolutionSpec var1) {
      this.spec = var1;
   }

   public HostVmfsVolume getVmfs() {
      return this.vmfs;
   }

   public void setVmfs(HostVmfsVolume var1) {
      this.vmfs = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
