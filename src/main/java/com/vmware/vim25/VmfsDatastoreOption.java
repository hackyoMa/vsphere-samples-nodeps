package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmfsDatastoreOption",
   propOrder = {"info", "spec"}
)
public class VmfsDatastoreOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected VmfsDatastoreBaseOption info;
   @XmlElement(
      required = true
   )
   protected VmfsDatastoreSpec spec;

   public VmfsDatastoreBaseOption getInfo() {
      return this.info;
   }

   public void setInfo(VmfsDatastoreBaseOption var1) {
      this.info = var1;
   }

   public VmfsDatastoreSpec getSpec() {
      return this.spec;
   }

   public void setSpec(VmfsDatastoreSpec var1) {
      this.spec = var1;
   }
}
