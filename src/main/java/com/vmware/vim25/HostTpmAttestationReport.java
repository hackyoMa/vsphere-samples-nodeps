package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostTpmAttestationReport",
   propOrder = {"tpmPcrValues", "tpmEvents", "tpmLogReliable"}
)
public class HostTpmAttestationReport extends DynamicData {
   @XmlElement(
      required = true
   )
   protected List<HostTpmDigestInfo> tpmPcrValues;
   @XmlElement(
      required = true
   )
   protected List<HostTpmEventLogEntry> tpmEvents;
   protected boolean tpmLogReliable;

   public List<HostTpmDigestInfo> getTpmPcrValues() {
      if (this.tpmPcrValues == null) {
         this.tpmPcrValues = new ArrayList();
      }

      return this.tpmPcrValues;
   }

   public List<HostTpmEventLogEntry> getTpmEvents() {
      if (this.tpmEvents == null) {
         this.tpmEvents = new ArrayList();
      }

      return this.tpmEvents;
   }

   public boolean isTpmLogReliable() {
      return this.tpmLogReliable;
   }

   public void setTpmLogReliable(boolean var1) {
      this.tpmLogReliable = var1;
   }
}
