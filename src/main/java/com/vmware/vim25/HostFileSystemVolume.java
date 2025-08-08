package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFileSystemVolume",
   propOrder = {"type", "name", "capacity"}
)
@XmlSeeAlso({HostVmfsVolume.class, HostVffsVolume.class, HostLocalFileSystemVolume.class, HostVfatVolume.class, HostPMemVolume.class, HostVvolVolume.class, HostNasVolume.class})
public class HostFileSystemVolume extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected String name;
   protected long capacity;

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public long getCapacity() {
      return this.capacity;
   }

   public void setCapacity(long var1) {
      this.capacity = var1;
   }
}
