package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReplicationConfigSpec",
   propOrder = {"generation", "vmReplicationId", "destination", "port", "rpo", "quiesceGuestEnabled", "paused", "oppUpdatesEnabled", "netCompressionEnabled", "netEncryptionEnabled", "encryptionDestination", "encryptionPort", "remoteCertificateThumbprint", "disk"}
)
public class ReplicationConfigSpec extends DynamicData {
   protected long generation;
   @XmlElement(
      required = true
   )
   protected String vmReplicationId;
   @XmlElement(
      required = true
   )
   protected String destination;
   protected int port;
   protected long rpo;
   protected boolean quiesceGuestEnabled;
   protected boolean paused;
   protected boolean oppUpdatesEnabled;
   protected Boolean netCompressionEnabled;
   protected Boolean netEncryptionEnabled;
   protected String encryptionDestination;
   protected Integer encryptionPort;
   protected String remoteCertificateThumbprint;
   protected List<ReplicationInfoDiskSettings> disk;

   public long getGeneration() {
      return this.generation;
   }

   public void setGeneration(long var1) {
      this.generation = var1;
   }

   public String getVmReplicationId() {
      return this.vmReplicationId;
   }

   public void setVmReplicationId(String var1) {
      this.vmReplicationId = var1;
   }

   public String getDestination() {
      return this.destination;
   }

   public void setDestination(String var1) {
      this.destination = var1;
   }

   public int getPort() {
      return this.port;
   }

   public void setPort(int var1) {
      this.port = var1;
   }

   public long getRpo() {
      return this.rpo;
   }

   public void setRpo(long var1) {
      this.rpo = var1;
   }

   public boolean isQuiesceGuestEnabled() {
      return this.quiesceGuestEnabled;
   }

   public void setQuiesceGuestEnabled(boolean var1) {
      this.quiesceGuestEnabled = var1;
   }

   public boolean isPaused() {
      return this.paused;
   }

   public void setPaused(boolean var1) {
      this.paused = var1;
   }

   public boolean isOppUpdatesEnabled() {
      return this.oppUpdatesEnabled;
   }

   public void setOppUpdatesEnabled(boolean var1) {
      this.oppUpdatesEnabled = var1;
   }

   public Boolean isNetCompressionEnabled() {
      return this.netCompressionEnabled;
   }

   public void setNetCompressionEnabled(Boolean var1) {
      this.netCompressionEnabled = var1;
   }

   public Boolean isNetEncryptionEnabled() {
      return this.netEncryptionEnabled;
   }

   public void setNetEncryptionEnabled(Boolean var1) {
      this.netEncryptionEnabled = var1;
   }

   public String getEncryptionDestination() {
      return this.encryptionDestination;
   }

   public void setEncryptionDestination(String var1) {
      this.encryptionDestination = var1;
   }

   public Integer getEncryptionPort() {
      return this.encryptionPort;
   }

   public void setEncryptionPort(Integer var1) {
      this.encryptionPort = var1;
   }

   public String getRemoteCertificateThumbprint() {
      return this.remoteCertificateThumbprint;
   }

   public void setRemoteCertificateThumbprint(String var1) {
      this.remoteCertificateThumbprint = var1;
   }

   public List<ReplicationInfoDiskSettings> getDisk() {
      if (this.disk == null) {
         this.disk = new ArrayList();
      }

      return this.disk;
   }
}
