package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AddFilterRequestType",
   propOrder = {"_this", "providerId", "filterName", "infoIds"}
)
public class AddFilterRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String providerId;
   @XmlElement(
      required = true
   )
   protected String filterName;
   protected List<String> infoIds;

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

   public String getFilterName() {
      return this.filterName;
   }

   public void setFilterName(String var1) {
      this.filterName = var1;
   }

   public List<String> getInfoIds() {
      if (this.infoIds == null) {
         this.infoIds = new ArrayList();
      }

      return this.infoIds;
   }
}
