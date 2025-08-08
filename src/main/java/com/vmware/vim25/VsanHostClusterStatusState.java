package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostClusterStatusState",
   propOrder = {"state", "completion"}
)
public class VsanHostClusterStatusState extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String state;
   protected VsanHostClusterStatusStateCompletionEstimate completion;

   public String getState() {
      return this.state;
   }

   public void setState(String var1) {
      this.state = var1;
   }

   public VsanHostClusterStatusStateCompletionEstimate getCompletion() {
      return this.completion;
   }

   public void setCompletion(VsanHostClusterStatusStateCompletionEstimate var1) {
      this.completion = var1;
   }
}
