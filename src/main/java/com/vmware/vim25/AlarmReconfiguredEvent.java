package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmReconfiguredEvent",
   propOrder = {"entity", "configChanges"}
)
public class AlarmReconfiguredEvent extends AlarmEvent {
   @XmlElement(
      required = true
   )
   protected ManagedEntityEventArgument entity;
   protected ChangesInfoEventArgument configChanges;

   public ManagedEntityEventArgument getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedEntityEventArgument var1) {
      this.entity = var1;
   }

   public ChangesInfoEventArgument getConfigChanges() {
      return this.configChanges;
   }

   public void setConfigChanges(ChangesInfoEventArgument var1) {
      this.configChanges = var1;
   }
}
