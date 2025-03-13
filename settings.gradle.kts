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

        maven("https://jitpack.io")
        //noinspection JcenterRepositoryObsolete
        jcenter() // Warning: this repositories is going to shut down soon
        maven("https://oss.sonatype.org/content/repositories/snapshots")
        maven("https://oss.jfrog.org/libs-snapshot")
    }
}

rootProject.name = "FileShredder"
include(":app")
