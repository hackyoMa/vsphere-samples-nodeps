package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchPortStatistics",
   propOrder = {"packetsInMulticast", "packetsOutMulticast", "bytesInMulticast", "bytesOutMulticast", "packetsInUnicast", "packetsOutUnicast", "bytesInUnicast", "bytesOutUnicast", "packetsInBroadcast", "packetsOutBroadcast", "bytesInBroadcast", "bytesOutBroadcast", "packetsInDropped", "packetsOutDropped", "packetsInException", "packetsOutException", "bytesInFromPnic", "bytesOutToPnic"}
)
public class DistributedVirtualSwitchPortStatistics extends DynamicData {
   protected long packetsInMulticast;
   protected long packetsOutMulticast;
   protected long bytesInMulticast;
   protected long bytesOutMulticast;
   protected long packetsInUnicast;
   protected long packetsOutUnicast;
   protected long bytesInUnicast;
   protected long bytesOutUnicast;
   protected long packetsInBroadcast;
   protected long packetsOutBroadcast;
   protected long bytesInBroadcast;
   protected long bytesOutBroadcast;
   protected long packetsInDropped;
   protected long packetsOutDropped;
   protected long packetsInException;
   protected long packetsOutException;
   protected Long bytesInFromPnic;
   protected Long bytesOutToPnic;

   public long getPacketsInMulticast() {
      return this.packetsInMulticast;
   }

   public void setPacketsInMulticast(long var1) {
      this.packetsInMulticast = var1;
   }

   public long getPacketsOutMulticast() {
      return this.packetsOutMulticast;
   }

   public void setPacketsOutMulticast(long var1) {
      this.packetsOutMulticast = var1;
   }

   public long getBytesInMulticast() {
      return this.bytesInMulticast;
   }

   public void setBytesInMulticast(long var1) {
      this.bytesInMulticast = var1;
   }

   public long getBytesOutMulticast() {
      return this.bytesOutMulticast;
   }

   public void setBytesOutMulticast(long var1) {
      this.bytesOutMulticast = var1;
   }

   public long getPacketsInUnicast() {
      return this.packetsInUnicast;
   }

   public void setPacketsInUnicast(long var1) {
      this.packetsInUnicast = var1;
   }

   public long getPacketsOutUnicast() {
      return this.packetsOutUnicast;
   }

   public void setPacketsOutUnicast(long var1) {
      this.packetsOutUnicast = var1;
   }

   public long getBytesInUnicast() {
      return this.bytesInUnicast;
   }

   public void setBytesInUnicast(long var1) {
      this.bytesInUnicast = var1;
   }

   public long getBytesOutUnicast() {
      return this.bytesOutUnicast;
   }

   public void setBytesOutUnicast(long var1) {
      this.bytesOutUnicast = var1;
   }

   public long getPacketsInBroadcast() {
      return this.packetsInBroadcast;
   }

   public void setPacketsInBroadcast(long var1) {
      this.packetsInBroadcast = var1;
   }

   public long getPacketsOutBroadcast() {
      return this.packetsOutBroadcast;
   }

   public void setPacketsOutBroadcast(long var1) {
      this.packetsOutBroadcast = var1;
   }

   public long getBytesInBroadcast() {
      return this.bytesInBroadcast;
   }

   public void setBytesInBroadcast(long var1) {
      this.bytesInBroadcast = var1;
   }

   public long getBytesOutBroadcast() {
      return this.bytesOutBroadcast;
   }

   public void setBytesOutBroadcast(long var1) {
      this.bytesOutBroadcast = var1;
   }

   public long getPacketsInDropped() {
      return this.packetsInDropped;
   }

   public void setPacketsInDropped(long var1) {
      this.packetsInDropped = var1;
   }

   public long getPacketsOutDropped() {
      return this.packetsOutDropped;
   }

   public void setPacketsOutDropped(long var1) {
      this.packetsOutDropped = var1;
   }

   public long getPacketsInException() {
      return this.packetsInException;
   }

   public void setPacketsInException(long var1) {
      this.packetsInException = var1;
   }

   public long getPacketsOutException() {
      return this.packetsOutException;
   }

   public void setPacketsOutException(long var1) {
      this.packetsOutException = var1;
   }

   public Long getBytesInFromPnic() {
      return this.bytesInFromPnic;
   }

   public void setBytesInFromPnic(Long var1) {
      this.bytesInFromPnic = var1;
   }

   public Long getBytesOutToPnic() {
      return this.bytesOutToPnic;
   }

   public void setBytesOutToPnic(Long var1) {
      this.bytesOutToPnic = var1;
   }
}
