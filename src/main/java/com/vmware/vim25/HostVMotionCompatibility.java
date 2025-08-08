package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVMotionCompatibility",
   propOrder = {"host", "compatibility"}
)
public class HostVMotionCompatibility extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected List<String> compatibility;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public List<String> getCompatibility() {
      if (this.compatibility == null) {
         this.compatibility = new ArrayList();
      }

      return this.compatibility;
   }
}
