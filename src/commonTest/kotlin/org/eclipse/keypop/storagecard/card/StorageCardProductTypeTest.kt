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
package org.eclipse.keypop.storagecard.card

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * The structural properties of each product are normative: the specification states them in the
 * table of the enumeration, and an implementation sizes its reads and writes on them. A wrong block
 * count or block size would corrupt a card, which no other check would catch.
 */
internal class StorageCardProductTypeTest {

  @Test
  fun declaresTheValuesOfTheSpecification() {
    assertEquals(
        listOf("MIFARE_ULTRALIGHT", "MIFARE_CLASSIC_1K", "MIFARE_CLASSIC_4K", "ST25_SRT512"),
        StorageCardProductType.entries.map { it.name })
  }

  @Test
  fun declaresTheStructuralPropertiesOfTheSpecification() {
    assertEquals(
        listOf(
            listOf(16, 4, false, true, false),
            listOf(64, 16, false, true, true),
            listOf(256, 16, false, true, true),
            listOf(16, 4, true, false, false)),
        StorageCardProductType.entries.map {
          listOf(
              it.blockCount,
              it.blockSize,
              it.hasSystemBlock,
              it.hasWriteAcknowledgment,
              it.hasAuthentication)
        })
  }
}
