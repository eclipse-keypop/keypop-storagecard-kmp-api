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
package org.eclipse.keypop.storagecard

import org.eclipse.keypop.reader.CardReader
import org.eclipse.keypop.storagecard.card.StorageCard
import org.eclipse.keypop.storagecard.card.StorageCardProductType
import org.eclipse.keypop.storagecard.card.StorageCardSelectionExtension
import org.eclipse.keypop.storagecard.transaction.StorageCardSecuritySettings
import org.eclipse.keypop.storagecard.transaction.StorageCardTransactionManager

/**
 * [Normative definition -- Terminal Storage Card API 2.0, Storage Card API
 * Factory](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_StorageCardApiFactory)
 *
 * @since 2.0.0
 */
public interface StorageCardApiFactory {
  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Create Storage Card Selection
   * Extension](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardApiFactory_createStorageCardSelectionExtension)
   *
   * @since 2.0.0
   */
  public fun createStorageCardSelectionExtension(
      productType: StorageCardProductType
  ): StorageCardSelectionExtension

  /**
   * [Normative definition -- Terminal Storage Card API 2.0, Create Storage Card Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#op_StorageCardApiFactory_createStorageCardTransactionManager)
   *
   * @since 2.0.0
   */
  public fun createStorageCardTransactionManager(
      reader: CardReader,
      card: StorageCard,
      securitySettings: StorageCardSecuritySettings
  ): StorageCardTransactionManager
}
