package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskDeltaDiskFormatsSupported",
   propOrder = {"datastoreType", "deltaDiskFormat"}
)
public class VirtualDiskDeltaDiskFormatsSupported extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String datastoreType;
   @XmlElement(
      required = true
   )
   protected ChoiceOption deltaDiskFormat;

   public String getDatastoreType() {
      return this.datastoreType;
   }

   public void setDatastoreType(String var1) {
      this.datastoreType = var1;
   }

   public ChoiceOption getDeltaDiskFormat() {
      return this.deltaDiskFormat;
   }

   public void setDeltaDiskFormat(ChoiceOption var1) {
      this.deltaDiskFormat = var1;
   }
}
