package com.vmware.vapi.data;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.MessageFactory;
import java.util.Arrays;

public final class SecretValue implements DataValue {
   public static final String STRING_REPRESENTATION = "<secret>";
   private static final long serialVersionUID = 1L;
   private final char[] value;

   public SecretValue(char[] value) {
      if (value == null) {
         throw new CoreException(MessageFactory.getMessage("vapi.data.secret.null.chararray"));
      } else {
         this.value = value;
      }
   }

   public DataType getType() {
      return DataType.SECRET;
   }

   public char[] getValue() {
      return this.value;
   }

   public void clear() {
      Arrays.fill(this.value, ' ');
   }

   public boolean equals(Object o) {
      if (o instanceof SecretValue) {
         SecretValue secret = (SecretValue)o;
         return Arrays.equals(this.value, secret.value);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Arrays.hashCode(this.value);
   }

   public String toString() {
      return "<secret>";
   }

   public void accept(ValueVisitor visitor) {
      visitor.visit(this);
   }

   public SecretValue copy() {
      return new SecretValue(Arrays.copyOf(this.value, this.value.length));
   }
}
