package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsHealthStatusChangeEvent",
   propOrder = {"switchUuid", "healthResult"}
)
@XmlSeeAlso({UplinkPortMtuSupportEvent.class, MtuMatchEvent.class, UplinkPortVlanTrunkedEvent.class, UplinkPortVlanUntrunkedEvent.class, TeamingMatchEvent.class, UplinkPortMtuNotSupportEvent.class, TeamingMisMatchEvent.class, MtuMismatchEvent.class})
public class DvsHealthStatusChangeEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected String switchUuid;
   protected HostMemberHealthCheckResult healthResult;

   public String getSwitchUuid() {
      return this.switchUuid;
   }

   public void setSwitchUuid(String var1) {
      this.switchUuid = var1;
   }

   public HostMemberHealthCheckResult getHealthResult() {
      return this.healthResult;
   }

   public void setHealthResult(HostMemberHealthCheckResult var1) {
      this.healthResult = var1;
   }
}
