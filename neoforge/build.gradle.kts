plugins {
    id("java-library")
    id("dev.architectury.loom")
    id("architectury-plugin")
    id("maven-publish")
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

architectury {
    platformSetupLoomIde()
    neoForge()
}

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    mappings(loom.officialMojangMappings())
    neoForge("net.neoforged:neoforge:${property("neoforge_version")}")
    modApi("dev.architectury:architectury-neoforge:${property("architectury_api_version")}")
    common(project(":common", configuration = "namedElements")) { isTransitive = false }
    shadowCommon(project(":common", configuration = "transformProductionNeoForge")) { isTransitive = false }
    modApi("com.qloak:qlibs-neoforge:${property("base_version")}+mc${property("minecraft_version")}")
}

configurations["shadowCommon"].apply {
    isCanBeResolved = true
    isCanBeConsumed = false
}

tasks.shadowJar {
    configurations = listOf(project.configurations["shadowCommon"])
    archiveClassifier.set("dev-shadow")
}

tasks.remapJar {
    inputFile.set(tasks.shadowJar.get().archiveFile)
    dependsOn(tasks.shadowJar)
}
