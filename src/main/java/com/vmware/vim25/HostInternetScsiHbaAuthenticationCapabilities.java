package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaAuthenticationCapabilities",
   propOrder = {"chapAuthSettable", "krb5AuthSettable", "srpAuthSettable", "spkmAuthSettable", "mutualChapSettable", "targetChapSettable", "targetMutualChapSettable"}
)
public class HostInternetScsiHbaAuthenticationCapabilities extends DynamicData {
   protected boolean chapAuthSettable;
   protected boolean krb5AuthSettable;
   protected boolean srpAuthSettable;
   protected boolean spkmAuthSettable;
   protected Boolean mutualChapSettable;
   protected Boolean targetChapSettable;
   protected Boolean targetMutualChapSettable;

   public boolean isChapAuthSettable() {
      return this.chapAuthSettable;
   }

   public void setChapAuthSettable(boolean var1) {
      this.chapAuthSettable = var1;
   }

   public boolean isKrb5AuthSettable() {
      return this.krb5AuthSettable;
   }

   public void setKrb5AuthSettable(boolean var1) {
      this.krb5AuthSettable = var1;
   }

   public boolean isSrpAuthSettable() {
      return this.srpAuthSettable;
   }

   public void setSrpAuthSettable(boolean var1) {
      this.srpAuthSettable = var1;
   }

   public boolean isSpkmAuthSettable() {
      return this.spkmAuthSettable;
   }

   public void setSpkmAuthSettable(boolean var1) {
      this.spkmAuthSettable = var1;
   }

   public Boolean isMutualChapSettable() {
      return this.mutualChapSettable;
   }

   public void setMutualChapSettable(Boolean var1) {
      this.mutualChapSettable = var1;
   }

   public Boolean isTargetChapSettable() {
      return this.targetChapSettable;
   }

   public void setTargetChapSettable(Boolean var1) {
      this.targetChapSettable = var1;
   }

   public Boolean isTargetMutualChapSettable() {
      return this.targetMutualChapSettable;
   }

   public void setTargetMutualChapSettable(Boolean var1) {
      this.targetMutualChapSettable = var1;
   }
}
