package com.vmware.vapi.bindings;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.internal.ClassLoaderUtil;
import com.vmware.vapi.internal.bindings.Stub;
import com.vmware.vapi.internal.bindings.TypeConverter;
import java.lang.reflect.Constructor;
import org.apache.commons.lang.Validate;

public final class StubFactory implements StubCreator {
   private static final String STUB_SUFFIX = "Stub";
   private final ApiProvider apiProvider;
   private final TypeConverter typeConverter;

   public StubFactory(ApiProvider apiProvider) {
      this(apiProvider, (TypeConverter)null);
   }

   public StubFactory(ApiProvider apiProvider, TypeConverter typeConverter) {
      Validate.notNull(apiProvider);
      this.apiProvider = apiProvider;
      this.typeConverter = typeConverter;
   }

   public <T extends Service> T createStub(Class<T> vapiIface) {
      return this.createStub(vapiIface, (StubConfigurationBase)null);
   }

   public <T extends Service> T createStub(Class<T> vapiIface, StubConfigurationBase config) {
      if (vapiIface == null) {
         throw new IllegalArgumentException("vapiIface is required");
      } else if (!vapiIface.isInterface()) {
         throw new IllegalArgumentException("vapiIface must represent Java interface");
      } else {
         if (config == null) {
            config = new StubConfiguration();
         }

         String implClassName = resolveStubClassName(vapiIface);

         try {
            ClassLoader cl = ClassLoaderUtil.getServiceClassLoader();
            Class<?> implClass = cl.loadClass(implClassName);
            if (!vapiIface.isAssignableFrom(implClass)) {
               throw new RuntimeException("Found stub implementation class which doesn't implement requested interface: " + vapiIface.getName());
            } else if (!Stub.class.isAssignableFrom(implClass)) {
               throw new RuntimeException("Found stub implementation class which doesn't extend " + Stub.class.getName());
            } else {
               return vapiIface.cast(this.instantiateStubClass((StubConfigurationBase)config, implClass));
            }
         } catch (RuntimeException var6) {
            throw var6;
         } catch (Exception var7) {
            throw new RuntimeException(var7);
         }
      }
   }

   private Object instantiateStubClass(StubConfigurationBase config, Class<?> implClass) throws Exception {
      Constructor ctor;
      if (this.typeConverter == null) {
         ctor = implClass.getConstructor(ApiProvider.class, StubConfigurationBase.class);
         ctor.setAccessible(true);
         return ctor.newInstance(this.apiProvider, config);
      } else {
         ctor = implClass.getConstructor(ApiProvider.class, TypeConverter.class, StubConfigurationBase.class);
         ctor.setAccessible(true);
         return ctor.newInstance(this.apiProvider, this.typeConverter, config);
      }
   }

   private static String resolveStubClassName(Class<?> vapiIface) {
      return vapiIface.getName() + "Stub";
   }
}
