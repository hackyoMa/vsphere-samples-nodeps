package com.vmware.vapi.metadata.metamodel;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.internal.bindings.Stub;
import com.vmware.vapi.internal.bindings.TypeConverter;

public class MetadataIdentifierStub extends Stub implements MetadataIdentifier {
   public MetadataIdentifierStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vapi.metadata.metamodel.metadata_identifier"), config);
   }

   public MetadataIdentifierStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }
}
