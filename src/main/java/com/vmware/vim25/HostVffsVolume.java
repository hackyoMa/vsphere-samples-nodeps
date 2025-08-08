package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVffsVolume",
   propOrder = {"majorVersion", "version", "uuid", "extent"}
)
public class HostVffsVolume extends HostFileSystemVolume {
   protected int majorVersion;
   @XmlElement(
      required = true
   )
   protected String version;
   @XmlElement(
      required = true
   )
   protected String uuid;
   @XmlElement(
      required = true
   )
   protected List<HostScsiDiskPartition> extent;

   public int getMajorVersion() {
      return this.majorVersion;
   }

   public void setMajorVersion(int var1) {
      this.majorVersion = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public List<HostScsiDiskPartition> getExtent() {
      if (this.extent == null) {
         this.extent = new ArrayList();
      }

      return this.extent;
   }
}
