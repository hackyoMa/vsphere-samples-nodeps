package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaAuthenticationProperties",
   propOrder = {"chapAuthEnabled", "chapName", "chapSecret", "chapAuthenticationType", "chapInherited", "mutualChapName", "mutualChapSecret", "mutualChapAuthenticationType", "mutualChapInherited"}
)
public class HostInternetScsiHbaAuthenticationProperties extends DynamicData {
   protected boolean chapAuthEnabled;
   protected String chapName;
   protected String chapSecret;
   protected String chapAuthenticationType;
   protected Boolean chapInherited;
   protected String mutualChapName;
   protected String mutualChapSecret;
   protected String mutualChapAuthenticationType;
   protected Boolean mutualChapInherited;

   public boolean isChapAuthEnabled() {
      return this.chapAuthEnabled;
   }

   public void setChapAuthEnabled(boolean var1) {
      this.chapAuthEnabled = var1;
   }

   public String getChapName() {
      return this.chapName;
   }

   public void setChapName(String var1) {
      this.chapName = var1;
   }

   public String getChapSecret() {
      return this.chapSecret;
   }

   public void setChapSecret(String var1) {
      this.chapSecret = var1;
   }

   public String getChapAuthenticationType() {
      return this.chapAuthenticationType;
   }

   public void setChapAuthenticationType(String var1) {
      this.chapAuthenticationType = var1;
   }

   public Boolean isChapInherited() {
      return this.chapInherited;
   }

   public void setChapInherited(Boolean var1) {
      this.chapInherited = var1;
   }

   public String getMutualChapName() {
      return this.mutualChapName;
   }

   public void setMutualChapName(String var1) {
      this.mutualChapName = var1;
   }

   public String getMutualChapSecret() {
      return this.mutualChapSecret;
   }

   public void setMutualChapSecret(String var1) {
      this.mutualChapSecret = var1;
   }

   public String getMutualChapAuthenticationType() {
      return this.mutualChapAuthenticationType;
   }

   public void setMutualChapAuthenticationType(String var1) {
      this.mutualChapAuthenticationType = var1;
   }

   public Boolean isMutualChapInherited() {
      return this.mutualChapInherited;
   }

   public void setMutualChapInherited(Boolean var1) {
      this.mutualChapInherited = var1;
   }
}
