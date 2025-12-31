/*
 * ROOT BUILD FILE
 *
 * This is the main Gradle build file for our monorepo.
 * Right now it's VERY simple - just Java support and basic configuration.
 *
 * As we learn, we'll add more here!
 */

// Tell Gradle this is a Java project
plugins {
    id("java")
}

// Configuration that applies to ALL modules in this monorepo
allprojects {
    group = "com.bradjava"           // Our organization name
    version = "0.1.0-SNAPSHOT"       // Project version (SNAPSHOT = still in development)

    repositories {
        mavenCentral()                // Where to download libraries from
    }
}

