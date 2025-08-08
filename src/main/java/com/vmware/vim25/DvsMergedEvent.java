package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsMergedEvent",
   propOrder = {"sourceDvs", "destinationDvs"}
)
public class DvsMergedEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected DvsEventArgument sourceDvs;
   @XmlElement(
      required = true
   )
   protected DvsEventArgument destinationDvs;

   public DvsEventArgument getSourceDvs() {
      return this.sourceDvs;
   }

   public void setSourceDvs(DvsEventArgument var1) {
      this.sourceDvs = var1;
   }

   public DvsEventArgument getDestinationDvs() {
      return this.destinationDvs;
   }

   public void setDestinationDvs(DvsEventArgument var1) {
      this.destinationDvs = var1;
   }
}
