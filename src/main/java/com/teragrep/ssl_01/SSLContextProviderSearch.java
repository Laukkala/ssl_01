/*
 * Plugin interface of SSLContextProvider for Java
 * Copyright (C) 2021-2024 Suomen Kanuuna Oy
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *
 *
 * Additional permission under GNU Affero General Public License version 3
 * section 7
 *
 * If you modify this Program, or any covered work, by linking or combining it
 * with other code, such other code is not for that reason alone subject to any
 * of the requirements of the GNU Affero GPL version 3 as long as this Program
 * is the same Program as licensed from Suomen Kanuuna Oy without any additional
 * modifications.
 *
 * Supplemented terms under GNU Affero General Public License version 3
 * section 7
 *
 * Origin of the software must be attributed to Suomen Kanuuna Oy. Any modified
 * versions must be marked as "Modified version of" The Program.
 *
 * Names of the licensors and authors may not be used for publicity purposes.
 *
 * No rights are granted for use of trade names, trademarks, or service marks
 * which are in The Program if any.
 *
 * Licensee must indemnify licensors and authors for any liability that these
 * contractual assumptions impose on licensors and authors.
 *
 * To the extent this program is licensed as part of the Commercial versions of
 * Teragrep, the applicable Commercial License may apply to this file if you as
 * a licensee so wish it.
 */
package com.teragrep.ssl_01;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/**
 * Capable of searching for instantiations of SSLContextProvider interface from classpath. Should be provided with a
 * fully qualified class name of the desired implementation and matching constructor arguments.
 */

public class SSLContextProviderSearch {

    private final String classname;
    private final Object[] arguments;

    public SSLContextProviderSearch() {
        this(SSLContextProviderStub.class.getName());
    }

    public SSLContextProviderSearch(final String className, final Object ... arguments) {
        this.classname = className;
        this.arguments = arguments;
    }

    public SSLContextProvider search() {
        try {
            final Class<?>[] argumentTypes = Arrays.stream(arguments).map(Object::getClass).toArray(Class<?>[]::new);
            final Constructor<?> constructor = Class.forName(classname).getDeclaredConstructor(argumentTypes);
            final SSLContextProvider provider = (SSLContextProvider) constructor.newInstance(arguments); // need to cast here
            return provider;
        }
        catch (
                final InstantiationException | IllegalAccessException | InvocationTargetException | ClassNotFoundException
                      | NoSuchMethodException e
        ) {
            throw new RuntimeException("Failed to instantiate SSLContextProvider with classname: " + classname, e);
        }
    }
}
