package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFlagInfo",
   propOrder = {"backgroundSnapshotsEnabled"}
)
public class HostFlagInfo extends DynamicData {
   protected Boolean backgroundSnapshotsEnabled;

   public Boolean isBackgroundSnapshotsEnabled() {
      return this.backgroundSnapshotsEnabled;
   }

   public void setBackgroundSnapshotsEnabled(Boolean var1) {
      this.backgroundSnapshotsEnabled = var1;
   }
}
