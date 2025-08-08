package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProfileValidationFailureInfo",
   propOrder = {"name", "annotation", "updateType", "host", "applyProfile", "failures", "faults"}
)
public class HostProfileValidationFailureInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String annotation;
   @XmlElement(
      required = true
   )
   protected String updateType;
   protected ManagedObjectReference host;
   protected HostApplyProfile applyProfile;
   protected List<ProfileUpdateFailedUpdateFailure> failures;
   protected List<LocalizedMethodFault> faults;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getAnnotation() {
      return this.annotation;
   }

   public void setAnnotation(String var1) {
      this.annotation = var1;
   }

   public String getUpdateType() {
      return this.updateType;
   }

   public void setUpdateType(String var1) {
      this.updateType = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public HostApplyProfile getApplyProfile() {
      return this.applyProfile;
   }

   public void setApplyProfile(HostApplyProfile var1) {
      this.applyProfile = var1;
   }

   public List<ProfileUpdateFailedUpdateFailure> getFailures() {
      if (this.failures == null) {
         this.failures = new ArrayList();
      }

      return this.failures;
   }

   public List<LocalizedMethodFault> getFaults() {
      if (this.faults == null) {
         this.faults = new ArrayList();
      }

      return this.faults;
   }
}
