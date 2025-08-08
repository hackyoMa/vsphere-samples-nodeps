package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ApplyHostConfigRequestType",
   propOrder = {"_this", "host", "configSpec", "userInput"}
)
public class ApplyHostConfigRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected HostConfigSpec configSpec;
   protected List<ProfileDeferredPolicyOptionParameter> userInput;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public HostConfigSpec getConfigSpec() {
      return this.configSpec;
   }

   public void setConfigSpec(HostConfigSpec var1) {
      this.configSpec = var1;
   }

   public List<ProfileDeferredPolicyOptionParameter> getUserInput() {
      if (this.userInput == null) {
         this.userInput = new ArrayList();
      }

      return this.userInput;
   }
}
