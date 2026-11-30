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

import org.eclipse.keypop.reader.selection.spi.BasicCardSelectionExtension
import org.eclipse.keypop.storagecard.MifareClassicKeyType

/**
 * [Normative definition -- Terminal Storage Card API 2.0, Storage Card Selection
 * Extension](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_StorageCardSelectionExtension)
 *
 * @since 2.0.0
 */
public interface StorageCardSelectionExtension : BasicCardSelectionExtension {
  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare Read
   * Block](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardSelectionExtension_prepareReadBlock)
   *
   * @since 2.0.0
   */
  public fun prepareReadBlock(blockAddress: Int): StorageCardSelectionExtension

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare Read
   * Blocks](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardSelectionExtension_prepareReadBlocks)
   *
   * @since 2.0.0
   */
  public fun prepareReadBlocks(
      fromBlockAddress: Int,
      toBlockAddress: Int
  ): StorageCardSelectionExtension

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare ST25 Read System
   * Block](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardSelectionExtension_prepareSt25ReadSystemBlock)
   *
   * @since 2.0.0
   */
  public fun prepareSt25ReadSystemBlock(): StorageCardSelectionExtension

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare MIFARE Classic Authenticate
   * With
   * Key](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardSelectionExtension_prepareMifareClassicAuthenticateWithKey)
   *
   * @since 2.0.0
   */
  public fun prepareMifareClassicAuthenticateWithKey(
      blockAddress: Int,
      mifareClassicKeyType: MifareClassicKeyType,
      key: ByteArray
  ): StorageCardSelectionExtension

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare MIFARE Classic Authenticate
   * With Key
   * Number](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardSelectionExtension_prepareMifareClassicAuthenticateWithKeyNumber)
   *
   * @since 2.0.0
   */
  public fun prepareMifareClassicAuthenticateWithKeyNumber(
      blockAddress: Int,
      mifareClassicKeyType: MifareClassicKeyType,
      keyNumber: Int
  ): StorageCardSelectionExtension
}
