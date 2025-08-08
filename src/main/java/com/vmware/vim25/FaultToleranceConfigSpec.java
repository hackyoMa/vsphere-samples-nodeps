package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FaultToleranceConfigSpec",
   propOrder = {"metaDataPath", "secondaryVmSpec"}
)
public class FaultToleranceConfigSpec extends DynamicData {
   protected FaultToleranceMetaSpec metaDataPath;
   protected FaultToleranceVMConfigSpec secondaryVmSpec;

   public FaultToleranceMetaSpec getMetaDataPath() {
      return this.metaDataPath;
   }

   public void setMetaDataPath(FaultToleranceMetaSpec var1) {
      this.metaDataPath = var1;
   }

   public FaultToleranceVMConfigSpec getSecondaryVmSpec() {
      return this.secondaryVmSpec;
   }

   public void setSecondaryVmSpec(FaultToleranceVMConfigSpec var1) {
      this.secondaryVmSpec = var1;
   }
}
