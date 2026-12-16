// The ICC simulator app: its own small Gradle project (same Gradle, Android Gradle Plugin and Kotlin versions
// as Driftwood's android/ project, so both build from the same offline cache).
pluginManagement {
    repositories {
        google()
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
rootProject.name = "icc-sim"
