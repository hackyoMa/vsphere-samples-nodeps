package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ConnectedIso",
   propOrder = {"cdrom", "filename"}
)
public class ConnectedIso extends OvfExport {
   @XmlElement(
      required = true
   )
   protected VirtualCdrom cdrom;
   @XmlElement(
      required = true
   )
   protected String filename;

   public VirtualCdrom getCdrom() {
      return this.cdrom;
   }

   public void setCdrom(VirtualCdrom var1) {
      this.cdrom = var1;
   }

   public String getFilename() {
      return this.filename;
   }

   public void setFilename(String var1) {
      this.filename = var1;
   }
}
