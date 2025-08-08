package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NicSettingMismatch",
   propOrder = {"numberOfNicsInSpec", "numberOfNicsInVM"}
)
public class NicSettingMismatch extends CustomizationFault {
   protected int numberOfNicsInSpec;
   protected int numberOfNicsInVM;

   public int getNumberOfNicsInSpec() {
      return this.numberOfNicsInSpec;
   }

   public void setNumberOfNicsInSpec(int var1) {
      this.numberOfNicsInSpec = var1;
   }

   public int getNumberOfNicsInVM() {
      return this.numberOfNicsInVM;
   }

   public void setNumberOfNicsInVM(int var1) {
      this.numberOfNicsInVM = var1;
   }
}
