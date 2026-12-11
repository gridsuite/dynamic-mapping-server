/**
 * Copyright (c) 2021, RTE (http://www.rte-france.com)
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */
package org.gridsuite.mapping.server.utils;

/**
 * @author Mathieu Scalbert <mathieu.scalbert at rte-france.com>
 */
public enum EquipmentType {
    GENERATOR,
    LOAD,
    OVERLOAD_MANAGEMENT,
    VOLTAGE,
    BUS,
    BUSBAR_SECTION,
    LINE,
    TWO_WINDINGS_TRANSFORMER,
    SHUNT_COMPENSATOR,
    HVDC_LINE,
    STATIC_VAR_COMPENSATOR
}
