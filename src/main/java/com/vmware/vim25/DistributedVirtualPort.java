package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualPort",
   propOrder = {"key", "config", "dvsUuid", "portgroupKey", "proxyHost", "connectee", "conflict", "conflictPortKey", "state", "connectionCookie", "lastStatusChange", "hostLocalPort"}
)
public class DistributedVirtualPort extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected DVPortConfigInfo config;
   @XmlElement(
      required = true
   )
   protected String dvsUuid;
   protected String portgroupKey;
   protected ManagedObjectReference proxyHost;
   protected DistributedVirtualSwitchPortConnectee connectee;
   protected boolean conflict;
   protected String conflictPortKey;
   protected DVPortState state;
   protected Integer connectionCookie;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastStatusChange;
   protected Boolean hostLocalPort;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public DVPortConfigInfo getConfig() {
      return this.config;
   }

   public void setConfig(DVPortConfigInfo var1) {
      this.config = var1;
   }

   public String getDvsUuid() {
      return this.dvsUuid;
   }

   public void setDvsUuid(String var1) {
      this.dvsUuid = var1;
   }

   public String getPortgroupKey() {
      return this.portgroupKey;
   }

   public void setPortgroupKey(String var1) {
      this.portgroupKey = var1;
   }

   public ManagedObjectReference getProxyHost() {
      return this.proxyHost;
   }

   public void setProxyHost(ManagedObjectReference var1) {
      this.proxyHost = var1;
   }

   public DistributedVirtualSwitchPortConnectee getConnectee() {
      return this.connectee;
   }

   public void setConnectee(DistributedVirtualSwitchPortConnectee var1) {
      this.connectee = var1;
   }

   public boolean isConflict() {
      return this.conflict;
   }

   public void setConflict(boolean var1) {
      this.conflict = var1;
   }

   public String getConflictPortKey() {
      return this.conflictPortKey;
   }

   public void setConflictPortKey(String var1) {
      this.conflictPortKey = var1;
   }

   public DVPortState getState() {
      return this.state;
   }

   public void setState(DVPortState var1) {
      this.state = var1;
   }

   public Integer getConnectionCookie() {
      return this.connectionCookie;
   }

   public void setConnectionCookie(Integer var1) {
      this.connectionCookie = var1;
   }

   public XMLGregorianCalendar getLastStatusChange() {
      return this.lastStatusChange;
   }

   public void setLastStatusChange(XMLGregorianCalendar var1) {
      this.lastStatusChange = var1;
   }

   public Boolean isHostLocalPort() {
      return this.hostLocalPort;
   }

   public void setHostLocalPort(Boolean var1) {
      this.hostLocalPort = var1;
   }
}
