package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineDefinedProfileSpec",
   propOrder = {"profileId", "replicationSpec", "profileData", "profileParams"}
)
public class VirtualMachineDefinedProfileSpec extends VirtualMachineProfileSpec {
   @XmlElement(
      required = true
   )
   protected String profileId;
   protected ReplicationSpec replicationSpec;
   protected VirtualMachineProfileRawData profileData;
   protected List<KeyValue> profileParams;

   public String getProfileId() {
      return this.profileId;
   }

   public void setProfileId(String var1) {
      this.profileId = var1;
   }

   public ReplicationSpec getReplicationSpec() {
      return this.replicationSpec;
   }

   public void setReplicationSpec(ReplicationSpec var1) {
      this.replicationSpec = var1;
   }

   public VirtualMachineProfileRawData getProfileData() {
      return this.profileData;
   }

   public void setProfileData(VirtualMachineProfileRawData var1) {
      this.profileData = var1;
   }

   public List<KeyValue> getProfileParams() {
      if (this.profileParams == null) {
         this.profileParams = new ArrayList();
      }

      return this.profileParams;
   }
}
