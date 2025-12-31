/*
 * SETTINGS FILE
 *
 * This file tells Gradle about our monorepo structure.
 *
 * Think of it as a "table of contents" for your project.
 * We'll add modules here as we create them.
 */

// Name of the root project
rootProject.name = "bradJava"

// Include order-service module
include("order-service")

