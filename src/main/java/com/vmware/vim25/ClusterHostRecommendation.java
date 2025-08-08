package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterHostRecommendation",
   propOrder = {"host", "rating"}
)
public class ClusterHostRecommendation extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected int rating;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public int getRating() {
      return this.rating;
   }

   public void setRating(int var1) {
      this.rating = var1;
   }
}
