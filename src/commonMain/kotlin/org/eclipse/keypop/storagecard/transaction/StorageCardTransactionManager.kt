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

import org.eclipse.keypop.reader.transaction.spi.CardTransactionManager
import org.eclipse.keypop.storagecard.MifareClassicKeyType

/**
 * [Normative definition -- Terminal Storage Card API 2.0, Storage Card Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_StorageCardTransactionManager)
 *
 * @since 2.0.0
 */
public interface StorageCardTransactionManager : CardTransactionManager {
  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare Read
   * Block](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardTransactionManager_prepareReadBlock)
   *
   * @since 2.0.0
   */
  public fun prepareReadBlock(blockAddress: Int): StorageCardTransactionManager

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare Read
   * Blocks](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardTransactionManager_prepareReadBlocks)
   *
   * @since 2.0.0
   */
  public fun prepareReadBlocks(
      fromBlockAddress: Int,
      toBlockAddress: Int
  ): StorageCardTransactionManager

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare ST25 Read System
   * Block](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardTransactionManager_prepareSt25ReadSystemBlock)
   *
   * @since 2.0.0
   */
  public fun prepareSt25ReadSystemBlock(): StorageCardTransactionManager

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare MIFARE Classic Authenticate
   * With
   * Key](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardTransactionManager_prepareMifareClassicAuthenticateWithKey)
   *
   * @since 2.0.0
   */
  public fun prepareMifareClassicAuthenticateWithKey(
      blockAddress: Int,
      mifareClassicKeyType: MifareClassicKeyType,
      key: ByteArray
  ): StorageCardTransactionManager

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare MIFARE Classic Authenticate
   * With Key
   * Number](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardTransactionManager_prepareMifareClassicAuthenticateWithKeyNumber)
   *
   * @since 2.0.0
   */
  public fun prepareMifareClassicAuthenticateWithKeyNumber(
      blockAddress: Int,
      mifareClassicKeyType: MifareClassicKeyType,
      keyNumber: Int
  ): StorageCardTransactionManager

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare Write
   * Blocks](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardTransactionManager_prepareWriteBlocks)
   *
   * @since 2.0.0
   */
  public fun prepareWriteBlocks(
      commandId: Int,
      fromBlockAddress: Int,
      data: ByteArray
  ): StorageCardTransactionManager

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Prepare ST25 Write System
   * Block](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardTransactionManager_prepareSt25WriteSystemBlock)
   *
   * @since 2.0.0
   */
  public fun prepareSt25WriteSystemBlock(
      commandId: Int,
      data: ByteArray
  ): StorageCardTransactionManager
}
