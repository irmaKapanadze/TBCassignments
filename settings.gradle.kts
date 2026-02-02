enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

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
        maven { url = uri("https://jitpack.io") }

    }

}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }

}

rootProject.name = "homework3"
include(":app")
include(":core:data")
include(":core:presentation")
include(":core:domain")
include(":feature:field:data")
include(":feature:field:presentation")
include(":feature:field:domain")
include(":core:design")
include(":core:util")
include(":core:res")
include(":feature:splash")
include(":feature:splash:presentation")
