package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasHostRecommendation",
   propOrder = {"host", "drsRating"}
)
public class ClusterDasHostRecommendation extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected Integer drsRating;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public Integer getDrsRating() {
      return this.drsRating;
   }

   public void setDrsRating(Integer var1) {
      this.drsRating = var1;
   }
}
