/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.storagecard.transaction

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * The default is normative: the specification states it in the Default column of the type, and an
 * application that declares no bound relies on it.
 */
internal class StorageCardSecuritySettingsTest {

  @Test
  fun appliesTheDefaultOfTheSpecification() {
    assertEquals(emptyMap(), StorageCardSecuritySettings().readCommandMaxDurationsUs)
  }
}
