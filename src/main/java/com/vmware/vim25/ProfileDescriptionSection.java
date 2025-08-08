package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileDescriptionSection",
   propOrder = {"description", "message"}
)
public class ProfileDescriptionSection extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ExtendedElementDescription description;
   protected List<LocalizableMessage> message;

   public ExtendedElementDescription getDescription() {
      return this.description;
   }

   public void setDescription(ExtendedElementDescription var1) {
      this.description = var1;
   }

   public List<LocalizableMessage> getMessage() {
      if (this.message == null) {
         this.message = new ArrayList();
      }

      return this.message;
   }
}
