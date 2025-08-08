package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ImportSpec",
   propOrder = {"entityConfig", "instantiationOst"}
)
@XmlSeeAlso({VirtualAppImportSpec.class, VirtualMachineImportSpec.class})
public class ImportSpec extends DynamicData {
   protected VAppEntityConfigInfo entityConfig;
   protected OvfConsumerOstNode instantiationOst;

   public VAppEntityConfigInfo getEntityConfig() {
      return this.entityConfig;
   }

   public void setEntityConfig(VAppEntityConfigInfo var1) {
      this.entityConfig = var1;
   }

   public OvfConsumerOstNode getInstantiationOst() {
      return this.instantiationOst;
   }

   public void setInstantiationOst(OvfConsumerOstNode var1) {
      this.instantiationOst = var1;
   }
}
