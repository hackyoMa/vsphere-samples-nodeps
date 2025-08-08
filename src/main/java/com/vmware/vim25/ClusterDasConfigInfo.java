package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasConfigInfo",
   propOrder = {"enabled", "vmMonitoring", "hostMonitoring", "vmComponentProtecting", "failoverLevel", "admissionControlPolicy", "admissionControlEnabled", "defaultVmSettings", "option", "heartbeatDatastore", "hbDatastoreCandidatePolicy"}
)
public class ClusterDasConfigInfo extends DynamicData {
   protected Boolean enabled;
   protected String vmMonitoring;
   protected String hostMonitoring;
   protected String vmComponentProtecting;
   protected Integer failoverLevel;
   protected ClusterDasAdmissionControlPolicy admissionControlPolicy;
   protected Boolean admissionControlEnabled;
   protected ClusterDasVmSettings defaultVmSettings;
   protected List<OptionValue> option;
   protected List<ManagedObjectReference> heartbeatDatastore;
   @XmlElement(
      name = "hBDatastoreCandidatePolicy"
   )
   protected String hbDatastoreCandidatePolicy;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public String getVmMonitoring() {
      return this.vmMonitoring;
   }

   public void setVmMonitoring(String var1) {
      this.vmMonitoring = var1;
   }

   public String getHostMonitoring() {
      return this.hostMonitoring;
   }

   public void setHostMonitoring(String var1) {
      this.hostMonitoring = var1;
   }

   public String getVmComponentProtecting() {
      return this.vmComponentProtecting;
   }

   public void setVmComponentProtecting(String var1) {
      this.vmComponentProtecting = var1;
   }

   public Integer getFailoverLevel() {
      return this.failoverLevel;
   }

   public void setFailoverLevel(Integer var1) {
      this.failoverLevel = var1;
   }

   public ClusterDasAdmissionControlPolicy getAdmissionControlPolicy() {
      return this.admissionControlPolicy;
   }

   public void setAdmissionControlPolicy(ClusterDasAdmissionControlPolicy var1) {
      this.admissionControlPolicy = var1;
   }

   public Boolean isAdmissionControlEnabled() {
      return this.admissionControlEnabled;
   }

   public void setAdmissionControlEnabled(Boolean var1) {
      this.admissionControlEnabled = var1;
   }

   public ClusterDasVmSettings getDefaultVmSettings() {
      return this.defaultVmSettings;
   }

   public void setDefaultVmSettings(ClusterDasVmSettings var1) {
      this.defaultVmSettings = var1;
   }

   public List<OptionValue> getOption() {
      if (this.option == null) {
         this.option = new ArrayList();
      }

      return this.option;
   }

   public List<ManagedObjectReference> getHeartbeatDatastore() {
      if (this.heartbeatDatastore == null) {
         this.heartbeatDatastore = new ArrayList();
      }

      return this.heartbeatDatastore;
   }

   public String getHBDatastoreCandidatePolicy() {
      return this.hbDatastoreCandidatePolicy;
   }

   public void setHBDatastoreCandidatePolicy(String var1) {
      this.hbDatastoreCandidatePolicy = var1;
   }
}
