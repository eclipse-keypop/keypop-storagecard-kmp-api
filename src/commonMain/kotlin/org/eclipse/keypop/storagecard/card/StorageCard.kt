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

import org.eclipse.keypop.reader.selection.spi.SmartCard

/**
 * [Normative definition -- Terminal Storage Card API 2.0, Storage
 * Card](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_StorageCard)
 *
 * @since 2.0.0
 */
public interface StorageCard : SmartCard {
  /**
   * [Normative definition -- Terminal Storage Card API 2.0,
   * `productType`](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#prop_StorageCard_productType)
   *
   * @since 2.0.0
   */
  public val productType: StorageCardProductType

  /**
   * [Normative definition -- Terminal Storage Card API 2.0,
   * `uid`](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#prop_StorageCard_uid)
   *
   * @since 2.0.0
   */
  public val uid: ByteArray

  /**
   * [Normative definition -- Terminal Storage Card API 2.0,
   * `st25SystemBlock`](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#prop_StorageCard_st25SystemBlock)
   *
   * @since 2.0.0
   */
  public val st25SystemBlock: ByteArray?

  /**
   * [Normative definition -- Terminal Storage Card API 2.0,
   * Block](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCard_block)
   *
   * @since 2.0.0
   */
  public fun block(blockAddress: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Storage Card API 2.0,
   * Blocks](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCard_blocks)
   *
   * @since 2.0.0
   */
  public fun blocks(fromBlockAddress: Int, toBlockAddress: Int): ByteArray?
}
