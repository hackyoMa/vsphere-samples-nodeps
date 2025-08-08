package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaDigestCapabilities",
   propOrder = {"headerDigestSettable", "dataDigestSettable", "targetHeaderDigestSettable", "targetDataDigestSettable"}
)
public class HostInternetScsiHbaDigestCapabilities extends DynamicData {
   protected Boolean headerDigestSettable;
   protected Boolean dataDigestSettable;
   protected Boolean targetHeaderDigestSettable;
   protected Boolean targetDataDigestSettable;

   public Boolean isHeaderDigestSettable() {
      return this.headerDigestSettable;
   }

   public void setHeaderDigestSettable(Boolean var1) {
      this.headerDigestSettable = var1;
   }

   public Boolean isDataDigestSettable() {
      return this.dataDigestSettable;
   }

   public void setDataDigestSettable(Boolean var1) {
      this.dataDigestSettable = var1;
   }

   public Boolean isTargetHeaderDigestSettable() {
      return this.targetHeaderDigestSettable;
   }

   public void setTargetHeaderDigestSettable(Boolean var1) {
      this.targetHeaderDigestSettable = var1;
   }

   public Boolean isTargetDataDigestSettable() {
      return this.targetDataDigestSettable;
   }

   public void setTargetDataDigestSettable(Boolean var1) {
      this.targetDataDigestSettable = var1;
   }
}
