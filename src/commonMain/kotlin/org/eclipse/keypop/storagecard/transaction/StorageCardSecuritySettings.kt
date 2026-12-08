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

import kotlin.jvm.JvmOverloads
import org.eclipse.keypop.storagecard.card.StorageCardProductType

/**
 * [Normative definition -- Terminal Storage Card API 2.0, Storage Card Security
 * Settings](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_StorageCardSecuritySettings)
 *
 * @since 2.0.0
 */
public data class StorageCardSecuritySettings
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Storage Card API 2.0, Storage Card Security Settings, row
     * `readCommandMaxDurationsUs`](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_StorageCardSecuritySettings)
     *
     * @since 2.0.0
     */
    val readCommandMaxDurationsUs: Map<StorageCardProductType, Long> = emptyMap()
)
