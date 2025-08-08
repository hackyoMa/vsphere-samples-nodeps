package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveKmipServersStatusRequestType",
   propOrder = {"_this", "clusters"}
)
public class RetrieveKmipServersStatusRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected List<KmipClusterInfo> clusters;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<KmipClusterInfo> getClusters() {
      if (this.clusters == null) {
         this.clusters = new ArrayList();
      }

      return this.clusters;
   }
}
