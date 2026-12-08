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

/**
 * [Normative definition -- Terminal Storage Card API 2.0, MIFARE Classic Key
 * Type](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_MifareClassicKeyType)
 *
 * @since 2.0.0
 */
public enum class MifareClassicKeyType {
  /**
   * [Normative definition -- Terminal Storage Card API 2.0, MIFARE Classic Key Type, row
   * `KEY_A`](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_MifareClassicKeyType)
   *
   * @since 2.0.0
   */
  KEY_A,
  /**
   * [Normative definition -- Terminal Storage Card API 2.0, MIFARE Classic Key Type, row
   * `KEY_B`](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_MifareClassicKeyType)
   *
   * @since 2.0.0
   */
  KEY_B
}
