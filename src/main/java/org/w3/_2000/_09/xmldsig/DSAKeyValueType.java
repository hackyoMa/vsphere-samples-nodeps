package org.w3._2000._09.xmldsig;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DSAKeyValueType",
   propOrder = {"p", "q", "g", "y", "j", "seed", "pgenCounter"}
)
public class DSAKeyValueType {
   @XmlElement(
      name = "P"
   )
   protected byte[] p;
   @XmlElement(
      name = "Q"
   )
   protected byte[] q;
   @XmlElement(
      name = "G"
   )
   protected byte[] g;
   @XmlElement(
      name = "Y",
      required = true
   )
   protected byte[] y;
   @XmlElement(
      name = "J"
   )
   protected byte[] j;
   @XmlElement(
      name = "Seed"
   )
   protected byte[] seed;
   @XmlElement(
      name = "PgenCounter"
   )
   protected byte[] pgenCounter;

   public byte[] getP() {
      return this.p;
   }

   public void setP(byte[] var1) {
      this.p = (byte[])var1;
   }

   public byte[] getQ() {
      return this.q;
   }

   public void setQ(byte[] var1) {
      this.q = (byte[])var1;
   }

   public byte[] getG() {
      return this.g;
   }

   public void setG(byte[] var1) {
      this.g = (byte[])var1;
   }

   public byte[] getY() {
      return this.y;
   }

   public void setY(byte[] var1) {
      this.y = (byte[])var1;
   }

   public byte[] getJ() {
      return this.j;
   }

   public void setJ(byte[] var1) {
      this.j = (byte[])var1;
   }

   public byte[] getSeed() {
      return this.seed;
   }

   public void setSeed(byte[] var1) {
      this.seed = (byte[])var1;
   }

   public byte[] getPgenCounter() {
      return this.pgenCounter;
   }

   public void setPgenCounter(byte[] var1) {
      this.pgenCounter = (byte[])var1;
   }
}
