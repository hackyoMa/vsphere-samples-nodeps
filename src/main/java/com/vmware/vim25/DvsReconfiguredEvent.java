package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsReconfiguredEvent",
   propOrder = {"configSpec", "configChanges"}
)
public class DvsReconfiguredEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected DVSConfigSpec configSpec;
   protected ChangesInfoEventArgument configChanges;

   public DVSConfigSpec getConfigSpec() {
      return this.configSpec;
   }

   public void setConfigSpec(DVSConfigSpec var1) {
      this.configSpec = var1;
   }

   public ChangesInfoEventArgument getConfigChanges() {
      return this.configChanges;
   }

   public void setConfigChanges(ChangesInfoEventArgument var1) {
      this.configChanges = var1;
   }
}
