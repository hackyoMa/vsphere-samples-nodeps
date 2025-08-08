package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SetMultipathLunPolicyRequestType",
   propOrder = {"_this", "lunId", "policy"}
)
public class SetMultipathLunPolicyRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String lunId;
   @XmlElement(
      required = true
   )
   protected HostMultipathInfoLogicalUnitPolicy policy;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getLunId() {
      return this.lunId;
   }

   public void setLunId(String var1) {
      this.lunId = var1;
   }

   public HostMultipathInfoLogicalUnitPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(HostMultipathInfoLogicalUnitPolicy var1) {
      this.policy = var1;
   }
}
