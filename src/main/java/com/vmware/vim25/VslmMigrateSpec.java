package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VslmMigrateSpec",
   propOrder = {"backingSpec", "profile", "consolidate"}
)
@XmlSeeAlso({VslmRelocateSpec.class, VslmCloneSpec.class})
public class VslmMigrateSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected VslmCreateSpecBackingSpec backingSpec;
   protected List<VirtualMachineProfileSpec> profile;
   protected Boolean consolidate;

   public VslmCreateSpecBackingSpec getBackingSpec() {
      return this.backingSpec;
   }

   public void setBackingSpec(VslmCreateSpecBackingSpec var1) {
      this.backingSpec = var1;
   }

   public List<VirtualMachineProfileSpec> getProfile() {
      if (this.profile == null) {
         this.profile = new ArrayList();
      }

      return this.profile;
   }

   public Boolean isConsolidate() {
      return this.consolidate;
   }

   public void setConsolidate(Boolean var1) {
      this.consolidate = var1;
   }
}
