
[1.0.1]
- Added custom exception files

[1.0.2]
- Added MutualFundSchemeConsumer model

[1.0.5]
- Correctly mapped the MutualFundDetail Model

[2.0.0]
- Moving common entities and jpa repositories to common module

[2.0.1]
- Made kafka topic names to an enum

[2.0.2]
- Moved postgresql package to common

[2.0.5]
- Added MutualFundSchemeDetail entity and repository

[2.0.8]
- Moved services and implementations of the mf to common module

[2.0.10]
- bug fixed

[2.0.11]
- Introduced util for mutualfund processing

[2.1.1]
- Introduced api to fetch mutual fund schemes

[2.1.13]
- Introduced last updated variable to mf_scheme and scheme_detail tables

[2.1.15]
- Added Google client with basic functionalities like refreshToken and mail fetch

[2.1.16]
- migrated common dependencies to xpense-common package

[2.1.17]
- introduced UserOauthToken model for internal service to service transactions

[2.1.21]
- Introduced AbstractHttpClient to handle http request

[2.1.22]
- Introduced SharedUserSetting object to transfer user settings without exposing PII information

[2.1.23]
- Introduced SharedUserSetting object to transfer user settings without exposing PII information

[2.1.24]
- Added Fetch user profile functionality for Google Client

[2.1.25]
- Created fetch History function in GoogleClient

[2.1.26]
- Added Kafka topic for hosting messageId from history

[2.1.27]
- Moved internal client to xpense-common

[2.1.28]
- Fixed issues with Internal client response parsing

[2.1.30]
- Added shared expense model

[2.1.31]
- added last4BankAccountNo to SharedExpenseModel

[2.1.32]
- Moved Kafka producer configuration to xpense-common

[2.1.33]
- Created kafka producer config for mailExpense

[2.1.34]
- SaveExpense function added to Internal client. Also refactored package structure

[2.1.35]
- Renamed UserOauthTokenConsumerModel to SharedOauthTokenModel

[2.1.36]
- Added endpoint to update mail details of user
