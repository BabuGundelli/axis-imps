# Introduction 
Axis-IMPS Payment Service
A Spring Boot–based IMPS Payment Service that handles /reqpay and /checktxn requests, integrates with IBM MQ (CHUB & EPH queues), and processes transactions for multiple services like EPH, Efkon, Fitjee, and Credit Card (CC).
This project implements the IMPS Inward Financial Transaction Flow for a bank.
It includes CBS account enquiry, account verification, financial credit posting, service type payment posting, and SMS triggering, with callbacks to NPCI.

# Getting Started
Features
Supports IMPS-style payment request flows:
P2P (Person-to-Person)
P2A (Person-to-Account)
P2FIR (Person-to-FIR)

Exposes secure REST APIs:
/reqpay – Accepts and initiates payment requests
/checktxn – Checks transaction status
udir/checktxn

Integrates with IBM MQ for:
CHUB Queue Communication
EPH Service Payment Posting

Oracle DB connectivity using Spring Data JPA
Asynchronous transaction handling with CBS
Centralized exception(IMPSException) & error code handling
JUnit 5 + Mockito test coverage

Tech Stack
Component ->	Technology
Language ->	Java 21
Framework ->	Spring Boot 3.5.0
Database ->	Oracle
Messaging ->	IBM MQ (CHUB, EPH)
Build Tool ->	Gradle
Testing ->	JUnit 5, Mockito

Modules Overview
core
Contains all REST API interfaces, constants, and common utility classes shared across modules.

imps-data
Holds Oracle database entities, Spring Data JPA repositories, and database-related utilities.

imps-dto

Provides DTO classes and converters used for transforming data between entities, VO objects, and API responses.

imps-common-vo
Includes Value Objects (VO) used for internal and external communication such as NPCI, CBS

inward-fin

Implements all business logic for IMPS inward flow — transaction identification, storing, and response callback preparation.

axis-imps-fin-inward (Main App)

The main Spring Boot application module responsible for exposing APIs (/reqpay, /checktxn), CBS enquiry, account verification, credit posting, service-type payment posting, loading configurations, and orchestrating the dependent modules.

# Build and Test
build: gradle clean build
run: java -jar axis-imps-fin-inward.1.0.0.jar
test: gradle test

# Contribute
Create an issue. outlining the fix, release or feature.
import the project to your local environment.
Hack on your changes.
Update the README.md with details of changes to any interface. This includes new environment variables, exposed ports, useful file locations, CLI parameters and new or changed configuration values.
Correctly format your commit message.
Every pull request requires a review from the team leads or managers