package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostMemberRuntimeInfo",
   propOrder = {"host", "status", "statusDetail", "healthCheckResult"}
)
public class HostMemberRuntimeInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected String status;
   protected String statusDetail;
   protected List<HostMemberHealthCheckResult> healthCheckResult;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }

   public String getStatusDetail() {
      return this.statusDetail;
   }

   public void setStatusDetail(String var1) {
      this.statusDetail = var1;
   }

   public List<HostMemberHealthCheckResult> getHealthCheckResult() {
      if (this.healthCheckResult == null) {
         this.healthCheckResult = new ArrayList();
      }

      return this.healthCheckResult;
   }
}
