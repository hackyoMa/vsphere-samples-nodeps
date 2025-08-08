package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileConfigInfo",
   propOrder = {"name", "annotation", "enabled"}
)
@XmlSeeAlso({HostProfileConfigInfo.class, ClusterProfileConfigInfo.class})
public class ProfileConfigInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected String annotation;
   protected boolean enabled;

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

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }
}
