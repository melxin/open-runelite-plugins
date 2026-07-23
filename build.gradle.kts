import ProjectVersions.projectVersion

buildscript {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    `java-library`
    checkstyle
    kotlin("jvm") version "1.8.0"
}

project.extra["GithubUrl"] = "https://github.com/melxin/open-runelite-plugins"
project.extra["GithubUserName"] = "melxin"
project.extra["GithubRepoName"] = "open-runelite-plugins"

apply<BootstrapPlugin>()

allprojects {
    group = "net.runelite"

    project.extra["PluginProvider"] = "melxin"
    project.extra["ProjectSupportUrl"] = ""
    project.extra["PluginLicense"] = "3-Clause BSD License"

    apply<JavaPlugin>()
    apply(plugin = "java-library")
    apply(plugin = "kotlin")
    apply(plugin = "checkstyle")

    repositories {
        mavenLocal()
        mavenCentral()
        maven(url = "https://repo.runelite.net")
    }

    dependencies {
        annotationProcessor(Libraries.lombok)
        annotationProcessor(Libraries.pf4j)

        //compileOnly("net.runelite:http-api:$runeliteVersion+")
        compileOnly("net.runelite:runelite-api:$projectVersion+")
        compileOnly("net.runelite:client:$projectVersion+")
        //compileOnly("net.unethicalite.rs:runescape-api:$runeliteVersion+")

        compileOnly(Libraries.guice)
        compileOnly(Libraries.javax)
        compileOnly(Libraries.lombok)
        compileOnly(Libraries.pf4j)
    }

    configure<JavaPluginConvention> {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    tasks {
        withType<JavaCompile> {
            options.encoding = "UTF-8"
        }

        withType<AbstractArchiveTask> {
            isPreserveFileTimestamps = false
            isReproducibleFileOrder = true
            dirMode = 493
            fileMode = 420
        }

        compileKotlin {
            kotlinOptions.jvmTarget = "11"
        }
    }
}
