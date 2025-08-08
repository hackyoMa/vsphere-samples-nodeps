package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanUpgradeSystemAPIBrokenIssue",
   propOrder = {"hosts"}
)
public class VsanUpgradeSystemAPIBrokenIssue extends VsanUpgradeSystemPreflightCheckIssue {
   @XmlElement(
      required = true
   )
   protected List<ManagedObjectReference> hosts;

   public List<ManagedObjectReference> getHosts() {
      if (this.hosts == null) {
         this.hosts = new ArrayList();
      }

      return this.hosts;
   }
}
