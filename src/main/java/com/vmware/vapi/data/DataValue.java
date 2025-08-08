package com.vmware.vapi.data;

import java.io.Serializable;

public interface DataValue extends Serializable {
   DataType getType();

   void accept(ValueVisitor var1);

   DataValue copy();
}
