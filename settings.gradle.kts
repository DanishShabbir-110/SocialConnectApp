pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "SocialConnectApp"
include(":app")
include(":domain:auth")
include(":core:network")
include(":core:di")
include(":data:auth")
include(":core:cache:datastore")
include(":core:shared")
include(":core:navigation")
include(":feature:auth:auth-api")
include(":feature:auth:auth-impl")
include(":core:designsystem")
include(":feature:feed:feed-api")
include(":feature:feed:feed-impl")
include(":domain:feed")
include(":data:feed")
