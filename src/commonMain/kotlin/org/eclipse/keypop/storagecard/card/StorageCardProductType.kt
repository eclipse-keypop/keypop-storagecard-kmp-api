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

import kotlin.jvm.JvmName

/**
 * [Normative definition -- Terminal Storage Card API 2.0, Storage Card Product
 * Type](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_StorageCardProductType)
 *
 * @since 2.0.0
 */
public enum class StorageCardProductType(
    /** @since 2.0.0 */
    public val blockCount: Int,
    /** @since 2.0.0 */
    public val blockSize: Int,
    /** @since 2.0.0 */
    @get:JvmName("hasSystemBlock") public val hasSystemBlock: Boolean,
    /** @since 2.0.0 */
    @get:JvmName("hasWriteAcknowledgment") public val hasWriteAcknowledgment: Boolean,
    /** @since 2.0.0 */
    @get:JvmName("hasAuthentication") public val hasAuthentication: Boolean
) {
  /** @since 2.0.0 */
  MIFARE_ULTRALIGHT(16, 4, false, true, false),
  /** @since 2.0.0 */
  MIFARE_CLASSIC_1K(64, 16, false, true, true),
  /** @since 2.0.0 */
  MIFARE_CLASSIC_4K(256, 16, false, true, true),
  /** @since 2.0.0 */
  ST25_SRT512(16, 4, true, false, false)
}
