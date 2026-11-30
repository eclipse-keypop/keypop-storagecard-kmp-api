# Module Keypop Storage Card KMP API

Kotlin Multiplatform transcription of the **Terminal Storage Card API** specification proposed by the
[Calypso Networks Association](https://calypsonet.org/), part of the [Keypop](https://keypop.org/) open-source
project hosted by the [Eclipse Foundation](https://www.eclipse.org/).

This API reads and writes the memory blocks of storage cards -- MIFARE Ultralight and Classic, ST25/SRT512 --
whose structural properties it exposes, together with the MIFARE Classic authentication they may require. It
declares no behaviour and carries no platform-specific code -- everything lives in the common source set.

The [UML class diagram of the specification](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/#sec_class_diagram) gives the overall
picture; the signatures below give the Kotlin one.

## Reading this documentation

Each type and each operation carries a link to its **normative definition** in the specification, and nothing
more. The descriptions are deliberately not duplicated here: the specification is the reference, and a copy
would age silently as the specification is corrected.

Those links target the `latest-2.0` alias of the published specification, which always resolves to the latest
patch of that minor version: this library and the specification share their major and minor version, each
advancing its own patch level.

- [Specification of the Terminal Storage Card API](https://docs.terminal-api.calypsonet.org/storagecard/latest-2.0/)
- [All Terminal API specifications](https://docs.terminal-api.calypsonet.org/)

## Structure

The three packages follow the logical namespaces of the specification: `storagecard` holds the entry point, the
key types and the errors, `storagecard.card` what a selected card exposes, and `storagecard.transaction` the
manager that prepares and runs the commands, together with its security settings.

Three interfaces and three errors of this module extend their counterparts in the Terminal Reader API, which it
therefore carries to its consumers as an `api` dependency.

## Platforms

Published for the **JVM** -- which also serves Android, the artifact being a Java 8 jar -- and for **iOS**
(`iosArm64`, `iosSimulatorArm64`, `iosX64`).
