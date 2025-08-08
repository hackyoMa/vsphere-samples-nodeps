package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EVCConfigFault",
   propOrder = {"faults"}
)
@XmlSeeAlso({EVCModeUnsupportedByHosts.class, EVCModeIllegalByVendor.class, EVCUnsupportedByHostSoftware.class, HeterogenousHostsBlockingEVC.class, EVCUnsupportedByHostHardware.class, DisconnectedHostsBlockingEVC.class, ActiveVMsBlockingEVC.class})
public class EVCConfigFault extends VimFault {
   protected List<LocalizedMethodFault> faults;

   public List<LocalizedMethodFault> getFaults() {
      if (this.faults == null) {
         this.faults = new ArrayList();
      }

      return this.faults;
   }
}
