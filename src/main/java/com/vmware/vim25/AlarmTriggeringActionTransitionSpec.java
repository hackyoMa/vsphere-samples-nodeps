package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmTriggeringActionTransitionSpec",
   propOrder = {"startState", "finalState", "repeats"}
)
public class AlarmTriggeringActionTransitionSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus startState;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus finalState;
   protected boolean repeats;

   public ManagedEntityStatus getStartState() {
      return this.startState;
   }

   public void setStartState(ManagedEntityStatus var1) {
      this.startState = var1;
   }

   public ManagedEntityStatus getFinalState() {
      return this.finalState;
   }

   public void setFinalState(ManagedEntityStatus var1) {
      this.finalState = var1;
   }

   public boolean isRepeats() {
      return this.repeats;
   }

   public void setRepeats(boolean var1) {
      this.repeats = var1;
   }
}
