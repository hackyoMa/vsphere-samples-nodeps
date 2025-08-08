package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MigrationFeatureNotSupported",
   propOrder = {"atSourceHost", "failedHostName", "failedHost"}
)
@XmlSeeAlso({IndependentDiskVMotionNotSupported.class, StorageVMotionNotSupported.class, UnsharedSwapVMotionNotSupported.class, FullStorageVMotionNotSupported.class, VMotionAcrossNetworkNotSupported.class, NonHomeRDMVMotionNotSupported.class})
public class MigrationFeatureNotSupported extends MigrationFault {
   protected boolean atSourceHost;
   @XmlElement(
      required = true
   )
   protected String failedHostName;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference failedHost;

   public boolean isAtSourceHost() {
      return this.atSourceHost;
   }

   public void setAtSourceHost(boolean var1) {
      this.atSourceHost = var1;
   }

   public String getFailedHostName() {
      return this.failedHostName;
   }

   public void setFailedHostName(String var1) {
      this.failedHostName = var1;
   }

   public ManagedObjectReference getFailedHost() {
      return this.failedHost;
   }

   public void setFailedHost(ManagedObjectReference var1) {
      this.failedHost = var1;
   }
}
