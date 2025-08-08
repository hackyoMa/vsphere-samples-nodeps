package com.vmware.vcenter.iso;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ImageDefinitions {
   public static final StructType __mountInput = __mountInputInit();
   public static final Type __mountOutput = new IdType("com.vmware.vcenter.vm.hardware.Cdrom");
   public static final StructType __unmountInput = __unmountInputInit();
   public static final Type __unmountOutput = new VoidType();

   private static StructType __mountInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("library_item", new IdType("com.vmware.content.library.Item"));
      fields.put("vm", new IdType("VirtualMachine"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __unmountInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("vm", new IdType("VirtualMachine"));
      fields.put("cdrom", new IdType("com.vmware.vcenter.vm.hardware.Cdrom"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
