package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VslmCreateSpec",
   propOrder = {"name", "keepAfterDeleteVm", "backingSpec", "capacityInMB", "profile"}
)
public class VslmCreateSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected Boolean keepAfterDeleteVm;
   @XmlElement(
      required = true
   )
   protected VslmCreateSpecBackingSpec backingSpec;
   protected long capacityInMB;
   protected List<VirtualMachineProfileSpec> profile;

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

   public VslmCreateSpecBackingSpec getBackingSpec() {
      return this.backingSpec;
   }

   public void setBackingSpec(VslmCreateSpecBackingSpec var1) {
      this.backingSpec = var1;
   }

   public long getCapacityInMB() {
      return this.capacityInMB;
   }

   public void setCapacityInMB(long var1) {
      this.capacityInMB = var1;
   }

   public List<VirtualMachineProfileSpec> getProfile() {
      if (this.profile == null) {
         this.profile = new ArrayList();
      }

      return this.profile;
   }
}
