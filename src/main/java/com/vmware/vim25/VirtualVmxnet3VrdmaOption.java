package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualVmxnet3VrdmaOption",
   propOrder = {"deviceProtocol"}
)
public class VirtualVmxnet3VrdmaOption extends VirtualVmxnet3Option {
   protected ChoiceOption deviceProtocol;

   public ChoiceOption getDeviceProtocol() {
      return this.deviceProtocol;
   }

   public void setDeviceProtocol(ChoiceOption var1) {
      this.deviceProtocol = var1;
   }
}
