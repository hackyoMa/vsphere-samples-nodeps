package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RemoveInternetScsiStaticTargetsRequestType",
   propOrder = {"_this", "iScsiHbaDevice", "targets"}
)
public class RemoveInternetScsiStaticTargetsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String iScsiHbaDevice;
   @XmlElement(
      required = true
   )
   protected List<HostInternetScsiHbaStaticTarget> targets;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getIScsiHbaDevice() {
      return this.iScsiHbaDevice;
   }

   public void setIScsiHbaDevice(String var1) {
      this.iScsiHbaDevice = var1;
   }

   public List<HostInternetScsiHbaStaticTarget> getTargets() {
      if (this.targets == null) {
         this.targets = new ArrayList();
      }

      return this.targets;
   }
}
