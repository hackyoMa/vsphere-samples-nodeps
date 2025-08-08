package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileReferenceHostChangedEvent",
   propOrder = {"referenceHost", "referenceHostName", "prevReferenceHostName"}
)
public class ProfileReferenceHostChangedEvent extends ProfileEvent {
   protected ManagedObjectReference referenceHost;
   protected String referenceHostName;
   protected String prevReferenceHostName;

   public ManagedObjectReference getReferenceHost() {
      return this.referenceHost;
   }

   public void setReferenceHost(ManagedObjectReference var1) {
      this.referenceHost = var1;
   }

   public String getReferenceHostName() {
      return this.referenceHostName;
   }

   public void setReferenceHostName(String var1) {
      this.referenceHostName = var1;
   }

   public String getPrevReferenceHostName() {
      return this.prevReferenceHostName;
   }

   public void setPrevReferenceHostName(String var1) {
      this.prevReferenceHostName = var1;
   }
}
