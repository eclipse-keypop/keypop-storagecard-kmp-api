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

import kotlin.jvm.JvmOverloads
import org.eclipse.keypop.reader.CardCommunicationException

/**
 * [Normative definition -- Terminal Storage Card API 2.0, Storage Card Card
 * Communication](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#type_StorageCardCardCommunication)
 *
 * @since 2.0.0
 */
public open class StorageCardCardCommunicationException
@JvmOverloads
constructor(message: String, cause: Throwable? = null) : CardCommunicationException(message, cause)
