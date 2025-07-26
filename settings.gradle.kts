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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Insurances"
include(":app")
include(":core")
include(":features:policies")
include(":features:policies:domain")
include(":features:policies:data")
include(":features:policies:presentation")
include(":features:policies:domain:usecase")

include(":features:home")
include(":features:home:domain")
include(":features:home:data")
include(":features:home:presentation")
include(":features:home:domain:usecase")

include(":features:claims")
include(":features:claims:domain")
include(":features:claims:data")
include(":features:claims:presentation")
include(":features:claims:domain:usecase")

include(":features:profile")
include(":features:profile:domain")
include(":features:profile:data")
include(":features:profile:presentation")
include(":features:profile:domain:usecase")
