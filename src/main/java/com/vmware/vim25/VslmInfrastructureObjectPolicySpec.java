package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "vslmInfrastructureObjectPolicySpec",
   propOrder = {"datastore", "profile"}
)
public class VslmInfrastructureObjectPolicySpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   protected List<VirtualMachineProfileSpec> profile;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public List<VirtualMachineProfileSpec> getProfile() {
      if (this.profile == null) {
         this.profile = new ArrayList();
      }

      return this.profile;
   }
}
