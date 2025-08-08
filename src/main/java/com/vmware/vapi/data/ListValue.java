package com.vmware.vapi.data;

import com.vmware.vapi.CoreException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public final class ListValue implements DataValue, Iterable<DataValue> {
   private static final long serialVersionUID = 1L;
   private final List<DataValue> list = new LinkedList();

   public DataType getType() {
      return DataType.LIST;
   }

   public void add(DataValue value) {
      this.list.add(value);
   }

   public void addAll(Collection<? extends DataValue> c) {
      this.list.addAll(c);
   }

   public boolean equals(Object o) {
      if (o instanceof ListValue) {
         ListValue otherList = (ListValue)o;
         return this.list.equals(otherList.list);
      } else {
         return false;
      }
   }

   public DataValue get(int index) {
      return (DataValue)this.list.get(index);
   }

   public int hashCode() {
      return this.list.hashCode();
   }

   public boolean isEmpty() {
      return this.list.isEmpty();
   }

   public Iterator<DataValue> iterator() {
      return Collections.unmodifiableList(this.list).iterator();
   }

   public int size() {
      return this.list.size();
   }

   public String toString() {
      return this.list.toString();
   }

   public List<DataValue> getList() {
      return Collections.unmodifiableList(this.list);
   }

   public List<Long> getIntegerList() {
      List<Long> intList = new LinkedList();
      Iterator i$ = this.list.iterator();

      while(i$.hasNext()) {
         DataValue dv = (DataValue)i$.next();
         if (dv instanceof OptionalValue) {
            intList.add(((OptionalValue)dv).getIntegerOrNull());
         } else {
            if (!(dv instanceof IntegerValue)) {
               throw new CoreException("vapi.data.list.get.mismatch", new String[]{"Integer", dv.getType().toString()});
            }

            intList.add(((IntegerValue)dv).getValue());
         }
      }

      return intList;
   }

   public List<Double> getDoubleList() {
      List<Double> dblList = new LinkedList();
      Iterator i$ = this.list.iterator();

      while(i$.hasNext()) {
         DataValue dv = (DataValue)i$.next();
         if (dv instanceof OptionalValue) {
            dblList.add(((OptionalValue)dv).getDoubleOrNull());
         } else {
            if (!(dv instanceof DoubleValue)) {
               throw new CoreException("vapi.data.list.get.mismatch", new String[]{"Double", dv.getType().toString()});
            }

            dblList.add(((DoubleValue)dv).getValue());
         }
      }

      return dblList;
   }

   public List<Boolean> getBooleanList() {
      List<Boolean> boolList = new LinkedList();
      Iterator i$ = this.list.iterator();

      while(i$.hasNext()) {
         DataValue dv = (DataValue)i$.next();
         if (dv instanceof OptionalValue) {
            boolList.add(((OptionalValue)dv).getBooleanOrNull());
         } else {
            if (!(dv instanceof BooleanValue)) {
               throw new CoreException("vapi.data.list.get.mismatch", new String[]{"Boolean", dv.getType().toString()});
            }

            boolList.add(((BooleanValue)dv).getValue());
         }
      }

      return boolList;
   }

   public List<String> getStringList() {
      List<String> strList = new LinkedList();
      Iterator i$ = this.list.iterator();

      while(i$.hasNext()) {
         DataValue dv = (DataValue)i$.next();
         if (dv instanceof OptionalValue) {
            strList.add(((OptionalValue)dv).getStringOrNull());
         } else {
            if (!(dv instanceof StringValue)) {
               throw new CoreException("vapi.data.list.get.mismatch", new String[]{"String", dv.getType().toString()});
            }

            strList.add(((StringValue)dv).getValue());
         }
      }

      return strList;
   }

   public List<char[]> getSecretList() {
      List<char[]> secretList = new LinkedList();
      Iterator i$ = this.list.iterator();

      while(i$.hasNext()) {
         DataValue dv = (DataValue)i$.next();
         if (dv instanceof OptionalValue) {
            secretList.add(((OptionalValue)dv).getSecretOrNull());
         } else {
            if (!(dv instanceof SecretValue)) {
               throw new CoreException("vapi.data.list.get.mismatch", new String[]{"Secret", dv.getType().toString()});
            }

            secretList.add(((SecretValue)dv).getValue());
         }
      }

      return secretList;
   }

   public static ListValue integerList(List<Long> intList) {
      ListValue listValue = new ListValue();
      Iterator i$ = intList.iterator();

      while(i$.hasNext()) {
         Long val = (Long)i$.next();
         listValue.add(new IntegerValue(val));
      }

      return listValue;
   }

   public static ListValue doubleList(List<Double> dblList) {
      ListValue listValue = new ListValue();
      Iterator i$ = dblList.iterator();

      while(i$.hasNext()) {
         Double val = (Double)i$.next();
         listValue.add(new DoubleValue(val));
      }

      return listValue;
   }

   public static ListValue booleanList(List<Boolean> boolList) {
      ListValue listValue = new ListValue();
      Iterator i$ = boolList.iterator();

      while(i$.hasNext()) {
         Boolean val = (Boolean)i$.next();
         listValue.add(BooleanValue.getInstance(val));
      }

      return listValue;
   }

   public static ListValue stringList(List<String> strList) {
      ListValue listValue = new ListValue();
      Iterator i$ = strList.iterator();

      while(i$.hasNext()) {
         String val = (String)i$.next();
         listValue.add(new StringValue(val));
      }

      return listValue;
   }

   public static ListValue secretList(List<char[]> secretList) {
      ListValue listValue = new ListValue();
      Iterator i$ = secretList.iterator();

      while(i$.hasNext()) {
         char[] val = (char[])i$.next();
         listValue.add(new SecretValue(val));
      }

      return listValue;
   }

   public static ListValue optionalIntegerList(List<Long> intList) {
      ListValue listValue = new ListValue();
      Iterator i$ = intList.iterator();

      while(i$.hasNext()) {
         Long val = (Long)i$.next();
         listValue.add(new OptionalValue(val));
      }

      return listValue;
   }

   public static ListValue optionalDoubleList(List<Double> dblList) {
      ListValue listValue = new ListValue();
      Iterator i$ = dblList.iterator();

      while(i$.hasNext()) {
         Double val = (Double)i$.next();
         listValue.add(new OptionalValue(val));
      }

      return listValue;
   }

   public static ListValue optionalBooleanList(List<Boolean> boolList) {
      ListValue listValue = new ListValue();
      Iterator i$ = boolList.iterator();

      while(i$.hasNext()) {
         Boolean val = (Boolean)i$.next();
         listValue.add(new OptionalValue(val));
      }

      return listValue;
   }

   public static ListValue optionalStringList(List<String> strList) {
      ListValue listValue = new ListValue();
      Iterator i$ = strList.iterator();

      while(i$.hasNext()) {
         String val = (String)i$.next();
         listValue.add(new OptionalValue(val));
      }

      return listValue;
   }

   public void accept(ValueVisitor visitor) {
      visitor.visit(this);
   }

   public ListValue copy() {
      ListValue result = new ListValue();
      Iterator i$ = this.list.iterator();

      while(i$.hasNext()) {
         DataValue element = (DataValue)i$.next();
         result.add(element.copy());
      }

      return result;
   }
}
