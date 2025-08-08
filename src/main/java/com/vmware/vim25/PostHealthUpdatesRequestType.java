package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PostHealthUpdatesRequestType",
   propOrder = {"_this", "providerId", "updates"}
)
public class PostHealthUpdatesRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String providerId;
   protected List<HealthUpdate> updates;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getProviderId() {
      return this.providerId;
   }

   public void setProviderId(String var1) {
      this.providerId = var1;
   }

   public List<HealthUpdate> getUpdates() {
      if (this.updates == null) {
         this.updates = new ArrayList();
      }

      return this.updates;
   }
}
