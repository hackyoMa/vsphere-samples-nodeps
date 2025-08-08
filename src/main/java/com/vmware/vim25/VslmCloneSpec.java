package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VslmCloneSpec",
   propOrder = {"name", "keepAfterDeleteVm"}
)
public class VslmCloneSpec extends VslmMigrateSpec {
   @XmlElement(
      required = true
   )
   protected String name;
   protected Boolean keepAfterDeleteVm;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public Boolean isKeepAfterDeleteVm() {
      return this.keepAfterDeleteVm;
   }

   public void setKeepAfterDeleteVm(Boolean var1) {
      this.keepAfterDeleteVm = var1;
   }
}
