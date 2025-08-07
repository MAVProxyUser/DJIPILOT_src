package com.google.gson.internal;

import com.google.gson.InstanceCreator;
import com.google.gson.internal.reflect.ReflectionAccessor;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

public final class ConstructorConstructor {
    private final ReflectionAccessor accessor;
    private final Map instanceCreators;

    public ConstructorConstructor(Map map0) {
        this.accessor = ReflectionAccessor.getInstance();
        this.instanceCreators = map0;
    }

    public ObjectConstructor get(TypeToken typeToken0) {
        Type type0 = typeToken0.getType();
        Class class0 = typeToken0.getRawType();
        InstanceCreator instanceCreator0 = (InstanceCreator)this.instanceCreators.get(type0);
        if(instanceCreator0 != null) {
            return new ObjectConstructor(instanceCreator0, type0) {
                final Type val$type;
                final InstanceCreator val$typeCreator;

                @Override  // com.google.gson.internal.ObjectConstructor
                public Object construct() {
                }
            };
        }
        InstanceCreator instanceCreator1 = (InstanceCreator)this.instanceCreators.get(class0);
        if(instanceCreator1 != null) {
            return new ObjectConstructor(instanceCreator1, type0) {
                final InstanceCreator val$rawTypeCreator;
                final Type val$type;

                {
                    ConstructorConstructor.this = constructorConstructor0;
                    this.val$rawTypeCreator = instanceCreator0;
                    this.val$type = type0;
                    super();
                }

                @Override  // com.google.gson.internal.ObjectConstructor
                public Object construct() {
                }
            };
        }
        ObjectConstructor objectConstructor0 = this.newDefaultConstructor(class0);
        if(objectConstructor0 != null) {
            return objectConstructor0;
        }
        ObjectConstructor objectConstructor1 = this.newDefaultImplementationConstructor(type0, class0);
        return objectConstructor1 == null ? this.newUnsafeAllocator(type0, class0) : objectConstructor1;
    }

    private ObjectConstructor newDefaultConstructor(Class class0) {

        class com.google.gson.internal.ConstructorConstructor.3 implements ObjectConstructor {
            final Constructor val$constructor;

            com.google.gson.internal.ConstructorConstructor.3(ConstructorConstructor constructorConstructor0, Constructor constructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
                try {
                    return this.val$constructor.newInstance(null);
                }
                catch(InstantiationException instantiationException0) {
                    throw new RuntimeException("Failed to invoke " + this.val$constructor + " with no args", instantiationException0);
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw new RuntimeException("Failed to invoke " + this.val$constructor + " with no args", invocationTargetException0.getTargetException());
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new AssertionError(illegalAccessException0);
                }
            }
        }

    }

    private ObjectConstructor newDefaultImplementationConstructor(Type type0, Class class0) {

        class com.google.gson.internal.ConstructorConstructor.10 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.10(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }


        class com.google.gson.internal.ConstructorConstructor.11 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.11(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }


        class com.google.gson.internal.ConstructorConstructor.12 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.12(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }


        class com.google.gson.internal.ConstructorConstructor.13 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.13(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }


        class com.google.gson.internal.ConstructorConstructor.4 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.4(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }


        class com.google.gson.internal.ConstructorConstructor.5 implements ObjectConstructor {
            final Type val$type;

            com.google.gson.internal.ConstructorConstructor.5(ConstructorConstructor constructorConstructor0, Type type0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }


        class com.google.gson.internal.ConstructorConstructor.6 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.6(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }


        class com.google.gson.internal.ConstructorConstructor.7 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.7(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }


        class com.google.gson.internal.ConstructorConstructor.8 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.8(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
                return new ArrayList();
            }
        }


        class com.google.gson.internal.ConstructorConstructor.9 implements ObjectConstructor {
            com.google.gson.internal.ConstructorConstructor.9(ConstructorConstructor constructorConstructor0) {
            }

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        }

    }

    private ObjectConstructor newUnsafeAllocator(Type type0, Class class0) {
        return new ObjectConstructor(class0, type0) {
            private final UnsafeAllocator unsafeAllocator;
            final Class val$rawType;
            final Type val$type;

            @Override  // com.google.gson.internal.ObjectConstructor
            public Object construct() {
            }
        };
    }

    @Override
    public String toString() {
    }
}

