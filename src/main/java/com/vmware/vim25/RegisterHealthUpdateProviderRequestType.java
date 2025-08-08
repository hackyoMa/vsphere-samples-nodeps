package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RegisterHealthUpdateProviderRequestType",
   propOrder = {"_this", "name", "healthUpdateInfo"}
)
public class RegisterHealthUpdateProviderRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String name;
   protected List<HealthUpdateInfo> healthUpdateInfo;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public List<HealthUpdateInfo> getHealthUpdateInfo() {
      if (this.healthUpdateInfo == null) {
         this.healthUpdateInfo = new ArrayList();
      }

      return this.healthUpdateInfo;
   }
}
