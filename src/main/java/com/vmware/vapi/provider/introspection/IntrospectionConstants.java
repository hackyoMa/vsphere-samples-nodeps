package com.vmware.vapi.provider.introspection;

import com.vmware.vapi.core.InterfaceIdentifier;

public interface IntrospectionConstants {
   InterfaceIdentifier PROVIDER_INTROSPECTION_SERVICE_ID = new InterfaceIdentifier("com.vmware.vapi.std.introspection.provider");
   InterfaceIdentifier SERVICE_INTROSPECTION_SERVICE_ID = new InterfaceIdentifier("com.vmware.vapi.std.introspection.service");
   InterfaceIdentifier OPERATION_INTROSPECTION_SERVICE_ID = new InterfaceIdentifier("com.vmware.vapi.std.introspection.operation");
}
