package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterProfileCompleteConfigSpec",
   propOrder = {"complyProfile"}
)
public class ClusterProfileCompleteConfigSpec extends ClusterProfileConfigSpec {
   protected ComplianceProfile complyProfile;

   public ComplianceProfile getComplyProfile() {
      return this.complyProfile;
   }

   public void setComplyProfile(ComplianceProfile var1) {
      this.complyProfile = var1;
   }
}
