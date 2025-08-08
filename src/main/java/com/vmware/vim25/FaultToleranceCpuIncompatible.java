package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FaultToleranceCpuIncompatible",
   propOrder = {"model", "family", "stepping"}
)
public class FaultToleranceCpuIncompatible extends CpuIncompatible {
   protected boolean model;
   protected boolean family;
   protected boolean stepping;

   public boolean isModel() {
      return this.model;
   }

   public void setModel(boolean var1) {
      this.model = var1;
   }

   public boolean isFamily() {
      return this.family;
   }

   public void setFamily(boolean var1) {
      this.family = var1;
   }

   public boolean isStepping() {
      return this.stepping;
   }

   public void setStepping(boolean var1) {
      this.stepping = var1;
   }
}
