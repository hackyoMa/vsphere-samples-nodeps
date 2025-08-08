package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmEvent",
   propOrder = {"alarm"}
)
@XmlSeeAlso({AlarmClearedEvent.class, AlarmActionTriggeredEvent.class, AlarmStatusChangedEvent.class, AlarmSnmpCompletedEvent.class, AlarmCreatedEvent.class, AlarmSnmpFailedEvent.class, AlarmAcknowledgedEvent.class, AlarmScriptFailedEvent.class, AlarmScriptCompleteEvent.class, AlarmReconfiguredEvent.class, AlarmRemovedEvent.class, AlarmEmailCompletedEvent.class, AlarmEmailFailedEvent.class})
public class AlarmEvent extends Event {
   @XmlElement(
      required = true
   )
   protected AlarmEventArgument alarm;

   public AlarmEventArgument getAlarm() {
      return this.alarm;
   }

   public void setAlarm(AlarmEventArgument var1) {
      this.alarm = var1;
   }
}
