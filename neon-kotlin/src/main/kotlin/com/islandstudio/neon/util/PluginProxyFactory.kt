package com.islandstudio.neon.util

import java.lang.reflect.InvocationHandler
import java.lang.reflect.Method
import java.lang.reflect.Proxy

object PluginProxyFactory {
    fun <T> createProxyInstance(classLoader: ClassLoader, interfaceType: Class<T>, target: Any): Any {
        return Proxy.newProxyInstance(classLoader, arrayOf(interfaceType), ProxyHandler(target))
    }

    private class ProxyHandler(private val target: Any): InvocationHandler {
        override fun invoke(proxy: Any, method: Method, args: Array<out Any?>?): Any? {
            /* Resolve equivalent method on child instance’s class */
            val childMethod = target.javaClass.getMethod(method.name,
                *method.parameterTypes.map { type ->
                    /* Remap parameter types into classloader if needed */
                    try {
                        Class.forName(type.name, false, target.javaClass.classLoader)
                    } catch (_: ClassNotFoundException) {
                        type
                    }
                }.toTypedArray()
            )

            return childMethod.invoke(target, *(args ?: emptyArray()))
        }

    }
}