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
import io.dropwizard.core.server.ServerFactory;
import io.dropwizard.jetty.ConnectorFactory;
import io.dropwizard.jetty.HttpConnectorFactory;

final class ServerFactoryFunctions
{
    private ServerFactoryFunctions()
    {
    }

    /**
     * Since Dropwizard 5.0.3 the admin connector is bound to the loopback address by default, which makes the admin port (e.g.
     * {@code 8081/healthcheck} and {@code 8081/metrics}) unreachable from outside the worker's container. This function restores the
     * previous behaviour of binding to all interfaces.
     *
     * @see https://github.com/dropwizard/dropwizard/pull/11442
     */
    public static void bindAdminConnectorsToAllInterfacesByDefault(final ServerFactory serverFactory)
    {
        if (serverFactory instanceof DefaultServerFactory defaultServerFactory) {
            for (final ConnectorFactory adminConnector : defaultServerFactory.getAdminConnectors()) {
                if (adminConnector instanceof HttpConnectorFactory httpConnectorFactory && httpConnectorFactory.getBindHost() == null) {
                    httpConnectorFactory.setBindHost("0.0.0.0");
                }
            }
        }
    }
}
