package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReadEnvironmentVariableInGuestRequestType",
   propOrder = {"_this", "vm", "auth", "names"}
)
public class ReadEnvironmentVariableInGuestRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected GuestAuthentication auth;
   protected List<String> names;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public GuestAuthentication getAuth() {
      return this.auth;
   }

   public void setAuth(GuestAuthentication var1) {
      this.auth = var1;
   }

   public List<String> getNames() {
      if (this.names == null) {
         this.names = new ArrayList();
      }

      return this.names;
   }
}
