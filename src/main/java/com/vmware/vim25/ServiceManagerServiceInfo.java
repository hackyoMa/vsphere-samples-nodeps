package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ServiceManagerServiceInfo",
   propOrder = {"serviceName", "location", "service", "description"}
)
public class ServiceManagerServiceInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String serviceName;
   protected List<String> location;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference service;
   @XmlElement(
      required = true
   )
   protected String description;

   public String getServiceName() {
      return this.serviceName;
   }

   public void setServiceName(String var1) {
      this.serviceName = var1;
   }

   public List<String> getLocation() {
      if (this.location == null) {
         this.location = new ArrayList();
      }

      return this.location;
   }

   public ManagedObjectReference getService() {
      return this.service;
   }

   public void setService(ManagedObjectReference var1) {
      this.service = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }
}
