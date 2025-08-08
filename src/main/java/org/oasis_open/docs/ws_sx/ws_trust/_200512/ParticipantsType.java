package org.oasis_open.docs.ws_sx.ws_trust._200512;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ParticipantsType",
   propOrder = {"primary", "participant"}
)
public class ParticipantsType {
   @XmlElement(
      name = "Primary"
   )
   protected ParticipantType primary;
   @XmlElement(
      name = "Participant"
   )
   protected List<ParticipantType> participant;

   public ParticipantType getPrimary() {
      return this.primary;
   }

   public void setPrimary(ParticipantType var1) {
      this.primary = var1;
   }

   public List<ParticipantType> getParticipant() {
      if (this.participant == null) {
         this.participant = new ArrayList();
      }

      return this.participant;
   }
}
