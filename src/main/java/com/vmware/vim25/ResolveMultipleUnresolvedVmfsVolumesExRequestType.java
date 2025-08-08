package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResolveMultipleUnresolvedVmfsVolumesExRequestType",
   propOrder = {"_this", "resolutionSpec"}
)
public class ResolveMultipleUnresolvedVmfsVolumesExRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected List<HostUnresolvedVmfsResolutionSpec> resolutionSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<HostUnresolvedVmfsResolutionSpec> getResolutionSpec() {
      if (this.resolutionSpec == null) {
         this.resolutionSpec = new ArrayList();
      }

      return this.resolutionSpec;
   }
}
