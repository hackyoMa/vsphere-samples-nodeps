package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProfileSerializedHostProfileSpec",
   propOrder = {"validatorHost", "validating"}
)
public class HostProfileSerializedHostProfileSpec extends ProfileSerializedCreateSpec {
   protected ManagedObjectReference validatorHost;
   protected Boolean validating;

   public ManagedObjectReference getValidatorHost() {
      return this.validatorHost;
   }

   public void setValidatorHost(ManagedObjectReference var1) {
      this.validatorHost = var1;
   }

   public Boolean isValidating() {
      return this.validating;
   }

   public void setValidating(Boolean var1) {
      this.validating = var1;
   }
}
