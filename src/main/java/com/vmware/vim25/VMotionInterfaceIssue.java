package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VMotionInterfaceIssue",
   propOrder = {"atSourceHost", "failedHost", "failedHostEntity"}
)
@XmlSeeAlso({VMotionLinkCapacityLow.class, VMotionLinkDown.class, VMotionNotLicensed.class, VMotionNotSupported.class, VMotionNotConfigured.class})
public class VMotionInterfaceIssue extends MigrationFault {
   protected boolean atSourceHost;
   @XmlElement(
      required = true
   )
   protected String failedHost;
   protected ManagedObjectReference failedHostEntity;

   public boolean isAtSourceHost() {
      return this.atSourceHost;
   }

   public void setAtSourceHost(boolean var1) {
      this.atSourceHost = var1;
   }

   public String getFailedHost() {
      return this.failedHost;
   }

   public void setFailedHost(String var1) {
      this.failedHost = var1;
   }

   public ManagedObjectReference getFailedHostEntity() {
      return this.failedHostEntity;
   }

   public void setFailedHostEntity(ManagedObjectReference var1) {
      this.failedHostEntity = var1;
   }
}
