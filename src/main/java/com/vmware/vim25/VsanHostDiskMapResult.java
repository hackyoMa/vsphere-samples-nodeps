package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostDiskMapResult",
   propOrder = {"mapping", "diskResult", "error"}
)
public class VsanHostDiskMapResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected VsanHostDiskMapping mapping;
   protected List<VsanHostDiskResult> diskResult;
   protected LocalizedMethodFault error;

   public VsanHostDiskMapping getMapping() {
      return this.mapping;
   }

   public void setMapping(VsanHostDiskMapping var1) {
      this.mapping = var1;
   }

   public List<VsanHostDiskResult> getDiskResult() {
      if (this.diskResult == null) {
         this.diskResult = new ArrayList();
      }

      return this.diskResult;
   }

   public LocalizedMethodFault getError() {
      return this.error;
   }

   public void setError(LocalizedMethodFault var1) {
      this.error = var1;
   }
}
