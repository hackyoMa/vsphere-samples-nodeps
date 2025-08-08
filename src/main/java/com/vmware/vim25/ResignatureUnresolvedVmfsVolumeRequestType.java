package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResignatureUnresolvedVmfsVolumeRequestType",
   propOrder = {"_this", "resolutionSpec"}
)
public class ResignatureUnresolvedVmfsVolumeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostUnresolvedVmfsResignatureSpec resolutionSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostUnresolvedVmfsResignatureSpec getResolutionSpec() {
      return this.resolutionSpec;
   }

   public void setResolutionSpec(HostUnresolvedVmfsResignatureSpec var1) {
      this.resolutionSpec = var1;
   }
}
