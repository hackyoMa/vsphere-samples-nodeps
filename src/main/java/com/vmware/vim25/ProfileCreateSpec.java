package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileCreateSpec",
   propOrder = {"name", "annotation", "enabled"}
)
@XmlSeeAlso({ClusterProfileCreateSpec.class, ProfileSerializedCreateSpec.class, HostProfileConfigSpec.class})
public class ProfileCreateSpec extends DynamicData {
   protected String name;
   protected String annotation;
   protected Boolean enabled;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getAnnotation() {
      return this.annotation;
   }

   public void setAnnotation(String var1) {
      this.annotation = var1;
   }

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }
}
