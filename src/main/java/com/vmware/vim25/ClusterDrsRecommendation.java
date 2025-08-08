package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDrsRecommendation",
   propOrder = {"key", "rating", "reason", "reasonText", "migrationList"}
)
public class ClusterDrsRecommendation extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   protected int rating;
   @XmlElement(
      required = true
   )
   protected String reason;
   @XmlElement(
      required = true
   )
   protected String reasonText;
   @XmlElement(
      required = true
   )
   protected List<ClusterDrsMigration> migrationList;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public int getRating() {
      return this.rating;
   }

   public void setRating(int var1) {
      this.rating = var1;
   }

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }

   public String getReasonText() {
      return this.reasonText;
   }

   public void setReasonText(String var1) {
      this.reasonText = var1;
   }

   public List<ClusterDrsMigration> getMigrationList() {
      if (this.migrationList == null) {
         this.migrationList = new ArrayList();
      }

      return this.migrationList;
   }
}
