/*
 * Copyright 2015-2027 Open Text.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.github.workerframework.core;

import io.dropwizard.core.server.DefaultServerFactory;
import io.dropwizard.jetty.HttpConnectorFactory;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ServerFactoryFunctionsTest
{
    @Test
    public void testDefaultAdminConnectorIsBoundToAllInterfaces()
    {
        final DefaultServerFactory serverFactory = new DefaultServerFactory();

        ServerFactoryFunctions.bindAdminConnectorsToAllInterfacesByDefault(serverFactory);

        Assert.assertEquals(serverFactory.getAdminConnectors().size(), 1);
        Assert.assertEquals(((HttpConnectorFactory) serverFactory.getAdminConnectors().get(0)).getBindHost(), "0.0.0.0");
    }

    @Test
    public void testExplicitAdminConnectorBindHostIsPreserved()
    {
        final HttpConnectorFactory unconfigured = new HttpConnectorFactory();
        final HttpConnectorFactory loopback = new HttpConnectorFactory();
        loopback.setBindHost("127.0.0.1");
        final DefaultServerFactory serverFactory = new DefaultServerFactory();
        serverFactory.setAdminConnectors(List.of(unconfigured, loopback));

        ServerFactoryFunctions.bindAdminConnectorsToAllInterfacesByDefault(serverFactory);

        Assert.assertEquals(unconfigured.getBindHost(), "0.0.0.0");
        Assert.assertEquals(loopback.getBindHost(), "127.0.0.1");
    }
}
