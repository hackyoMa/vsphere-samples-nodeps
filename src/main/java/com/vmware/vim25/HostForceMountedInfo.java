package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostForceMountedInfo",
   propOrder = {"persist", "mounted"}
)
public class HostForceMountedInfo extends DynamicData {
   protected boolean persist;
   protected boolean mounted;

   public boolean isPersist() {
      return this.persist;
   }

   public void setPersist(boolean var1) {
      this.persist = var1;
   }

   public boolean isMounted() {
      return this.mounted;
   }

   public void setMounted(boolean var1) {
      this.mounted = var1;
   }
}
