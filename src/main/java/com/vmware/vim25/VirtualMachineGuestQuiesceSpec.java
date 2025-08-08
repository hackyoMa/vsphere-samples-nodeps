package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineGuestQuiesceSpec",
   propOrder = {"timeout"}
)
@XmlSeeAlso({VirtualMachineWindowsQuiesceSpec.class})
public class VirtualMachineGuestQuiesceSpec extends DynamicData {
   protected Integer timeout;

   public Integer getTimeout() {
      return this.timeout;
   }

   public void setTimeout(Integer var1) {
      this.timeout = var1;
   }
}
