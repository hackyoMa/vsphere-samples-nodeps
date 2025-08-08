package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateDefaultPolicyRequestType",
   propOrder = {"_this", "defaultPolicy"}
)
public class UpdateDefaultPolicyRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostFirewallDefaultPolicy defaultPolicy;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostFirewallDefaultPolicy getDefaultPolicy() {
      return this.defaultPolicy;
   }

   public void setDefaultPolicy(HostFirewallDefaultPolicy var1) {
      this.defaultPolicy = var1;
   }
}
