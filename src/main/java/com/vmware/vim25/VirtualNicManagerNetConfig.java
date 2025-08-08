package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualNicManagerNetConfig",
   propOrder = {"nicType", "multiSelectAllowed", "candidateVnic", "selectedVnic"}
)
public class VirtualNicManagerNetConfig extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String nicType;
   protected boolean multiSelectAllowed;
   protected List<HostVirtualNic> candidateVnic;
   protected List<String> selectedVnic;

   public String getNicType() {
      return this.nicType;
   }

   public void setNicType(String var1) {
      this.nicType = var1;
   }

   public boolean isMultiSelectAllowed() {
      return this.multiSelectAllowed;
   }

   public void setMultiSelectAllowed(boolean var1) {
      this.multiSelectAllowed = var1;
   }

   public List<HostVirtualNic> getCandidateVnic() {
      if (this.candidateVnic == null) {
         this.candidateVnic = new ArrayList();
      }

      return this.candidateVnic;
   }

   public List<String> getSelectedVnic() {
      if (this.selectedVnic == null) {
         this.selectedVnic = new ArrayList();
      }

      return this.selectedVnic;
   }
}
