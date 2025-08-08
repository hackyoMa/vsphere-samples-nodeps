package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourcePoolReconfiguredEvent",
   propOrder = {"configChanges"}
)
public class ResourcePoolReconfiguredEvent extends ResourcePoolEvent {
   protected ChangesInfoEventArgument configChanges;

   public ChangesInfoEventArgument getConfigChanges() {
      return this.configChanges;
   }

   public void setConfigChanges(ChangesInfoEventArgument var1) {
      this.configChanges = var1;
   }
}
