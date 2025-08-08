package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmfsDatastoreSingleExtentOption",
   propOrder = {"vmfsExtent"}
)
@XmlSeeAlso({VmfsDatastoreAllExtentOption.class})
public class VmfsDatastoreSingleExtentOption extends VmfsDatastoreBaseOption {
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionBlockRange vmfsExtent;

   public HostDiskPartitionBlockRange getVmfsExtent() {
      return this.vmfsExtent;
   }

   public void setVmfsExtent(HostDiskPartitionBlockRange var1) {
      this.vmfsExtent = var1;
   }
}
