package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmFaultToleranceInvalidFileBacking",
   propOrder = {"backingType", "backingFilename"}
)
public class VmFaultToleranceInvalidFileBacking extends VmFaultToleranceIssue {
   protected String backingType;
   protected String backingFilename;

   public String getBackingType() {
      return this.backingType;
   }

   public void setBackingType(String var1) {
      this.backingType = var1;
   }

   public String getBackingFilename() {
      return this.backingFilename;
   }

   public void setBackingFilename(String var1) {
      this.backingFilename = var1;
   }
}
