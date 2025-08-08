package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProfileManagerHostToConfigSpecMap",
   propOrder = {"host", "configSpec"}
)
public class HostProfileManagerHostToConfigSpecMap extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected AnswerFileCreateSpec configSpec;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public AnswerFileCreateSpec getConfigSpec() {
      return this.configSpec;
   }

   public void setConfigSpec(AnswerFileCreateSpec var1) {
      this.configSpec = var1;
   }
}
