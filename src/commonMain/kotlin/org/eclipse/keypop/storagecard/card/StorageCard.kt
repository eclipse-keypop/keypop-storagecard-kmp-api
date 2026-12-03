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
   * [Normative definition -- Terminal Storage Card API 2.0, Get Product
   * Type](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCard_getProductType)
   *
   * @since 2.0.0
   */
  public fun getProductType(): StorageCardProductType

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Get
   * UID](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCard_getUid)
   *
   * @since 2.0.0
   */
  public fun getUid(): ByteArray

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Get
   * Block](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCard_getBlock)
   *
   * @since 2.0.0
   */
  public fun getBlock(blockAddress: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Get
   * Blocks](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCard_getBlocks)
   *
   * @since 2.0.0
   */
  public fun getBlocks(fromBlockAddress: Int, toBlockAddress: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Get ST25 System
   * Block](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCard_getSt25SystemBlock)
   *
   * @since 2.0.0
   */
  public fun getSt25SystemBlock(): ByteArray?
}
