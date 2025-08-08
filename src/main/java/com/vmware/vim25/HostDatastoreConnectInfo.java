package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDatastoreConnectInfo",
   propOrder = {"summary"}
)
@XmlSeeAlso({HostDatastoreExistsConnectInfo.class, HostDatastoreNameConflictConnectInfo.class})
public class HostDatastoreConnectInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected DatastoreSummary summary;

   public DatastoreSummary getSummary() {
      return this.summary;
   }

   public void setSummary(DatastoreSummary var1) {
      this.summary = var1;
   }
}
