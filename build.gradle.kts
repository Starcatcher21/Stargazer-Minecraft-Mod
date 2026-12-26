import gg.meza.stonecraft.mod

plugins {
    id("gg.meza.stonecraft")
    id("com.hypherionmc.modutils.modpublisher") version "2.2.4"
}

// build.gradle.kts
repositories {
    mavenLocal()
    mavenCentral()
    maven("https://cursemaven.com")
    maven("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/")
    maven("https://modmaven.dev/")
    maven("https://api.modrinth.com/maven")
    maven("https://maven.shedaniel.me")
    maven("https://maven.neoforged.net/releases/")
    maven("https://maven.parchmentmc.org")
    maven("https://cursemaven.com")
}

subprojects {
    sourceSets {
        named("main") {
            resources {
                srcDirs(generatedDir)
            }
        }
    }
    if (project.name.contains("fabric")) {
        loom {
            accessWidenerPath = file("src/main/resources/stargazer.accesswidener")
        }
    }

    if (project.name == "1.21.1-neoforge") {
        pluginManager.withPlugin("dev.architectury.loom") {
            dependencies {
                // The Minecraft dependency is usually added by Stonecraft;
                // only add it if it's missing in your setup.
                // minecraft("com.mojang:minecraft:${stonecutter.current.version}")

                "mappings"(
                    loom.layered {
                        officialMojangMappings()
                        parchment(
                            "org.parchmentmc.data:parchment-1.21.1:" +
                                    "${project.mod.prop("parchment_mappings_version")}@zip"
                        )
                    }
                )
            }
        }
    }
}

loom {
    version = project.mod.version
    enableTransitiveAccessWideners = true
    runs.named("client") {
        programArgs("--uuid", "00000000-0000-0000-0000-000000000000")
    }
}

// Add generated datagen assets to main resource source set
val generatedDir = file("src/main/generated")

fabricApi {
    configureDataGeneration {
        client = true
        createRunConfiguration = false
    }
}

// Ensure the generated resources are included in the source sets
sourceSets {
    main {
        resources {
            srcDir(generatedDir)
        }
    }
}

modSettings {
    clientOptions {
        fov = 110
        guiScale = 3
        narrator = false
        darkBackground = true
        musicVolume = 0.0
    }

    variableReplacements =
        mapOf(
            "minecraftVersionVirtual" to stonecutter.current.version,
            "forgeLoaderVersion" to
                    if (project.mod.isForge) {
                        project.mod
                            .prop("forge_version")
                            .substringAfter("-")
                            .substringBefore(".")
                    } else {
                        ""
                    },
        )
}

java {
    val javaVersion = when {
        // 1.21.1 targets Java 21
        stonecutter.current.project.startsWith("1.21.1") -> 21
        // 26.2 and 26.3 both target Java 25
        stonecutter.current.project.startsWith("26.1.2") -> 25
        stonecutter.current.project.startsWith("26.2") -> 25
        stonecutter.current.project.startsWith("26.3") -> 25
        // Fallback (should not normally be hit)
        else -> 21
    }
    toolchain.languageVersion.set(JavaLanguageVersion.of(javaVersion))
}

dependencies {
    val isFabric   = project.mod.isFabric
    val isNeoForge = stonecutter.current.project.endsWith("-neoforge")
    val is121      = stonecutter.current.project.startsWith("1.21.1")

    // --- Fabric API (Fabric only) ---
    if (isFabric) {
        implementation("net.fabricmc.fabric-api:fabric-api:${project.mod.prop("fabric_version")}")
        implementation("net.fabricmc:fabric-loader:${project.mod.loader}")
    }

    // --- GeckoLib ---
    val geckolibGroup = if (is121) "software.bernie.geckolib" else "com.geckolib"
    val geckolibVer   = project.mod.prop("geckolib_version")
    if (isFabric) {
        implementation("$geckolibGroup:geckolib-fabric-${stonecutter.current.version}:$geckolibVer")
    } else if (isNeoForge) {
        implementation("$geckolibGroup:geckolib-neoforge-${stonecutter.current.version}:$geckolibVer")
    }

    // --- Roughly Enough Items (REI) ---
    val reiVersion = project.mod.prop("rei_version")
    if (isFabric) {
        compileOnly("me.shedaniel:RoughlyEnoughItems-api:$reiVersion")
        compileOnly("me.shedaniel:RoughlyEnoughItems-api-fabric:$reiVersion")
        runtimeOnly("me.shedaniel:RoughlyEnoughItems-fabric:$reiVersion")
    } else if (isNeoForge) {
        compileOnly("me.shedaniel:RoughlyEnoughItems-api-neoforge:$reiVersion")
        runtimeOnly("me.shedaniel:RoughlyEnoughItems-neoforge:$reiVersion")
    }

    val jeiVersion = project.mod.prop("jei_version")
    if (isFabric) {
        compileOnly("mezz.jei:jei-${stonecutter.current.version}-fabric-api:$jeiVersion")
        runtimeOnly("mezz.jei:jei-${stonecutter.current.version}-fabric:$jeiVersion")
    } else if (isNeoForge) {
        compileOnly("mezz.jei:jei-${stonecutter.current.version}-neoforge-api:$jeiVersion")
        runtimeOnly("mezz.jei:jei-${stonecutter.current.version}-neoforge:$jeiVersion")
    }

    // --- Cloth Config ---
    val clothVer = project.mod.prop("cloth_config_version")
    if (isFabric) {
        api("maven.modrinth:cloth-config:$clothVer+fabric")
    } else if (isNeoForge) {
        implementation("maven.modrinth:cloth-config:$clothVer+neoforge")
    }

    // --- Architectury API ---
    val archVer = project.mod.prop("architectury_api_version")
    if (isFabric) {
        implementation("dev.architectury:architectury:${archVer}")
        api("dev.architectury:architectury-fabric:$archVer")
    } else if (isNeoForge) {
        implementation("dev.architectury:architectury-neoforge:$archVer") {
            exclude(group = "dev.architectury", module = "architectury")
        }
    }

    // --- StarLib ---
    val classifier = if (is121) ":dev" else ""

    if (isFabric) {
        implementation("com.github.starcatcher21.starlib:${project.mod.prop("starlib_version")}-${stonecutter.current.version}:fabric$classifier@jar")
    } else if (isNeoForge) {
        implementation("com.github.starcatcher21.starlib:${project.mod.prop("starlib_version")}-${stonecutter.current.version}:neoforge$classifier@jar")
    }


    // --- Fabric Energy API (teamreborn:energy, Fabric only) ---
    if (isFabric) {
        implementation("teamreborn:energy:${project.mod.prop("energy_version")}") {
            isTransitive = false
        }
    }
}

tasks.jar {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

val loader = project.name.substringAfterLast('-')
val mcVersion = project.name.substringBeforeLast('-')

val dotenv: Map<String, String> = rootProject.file(".env")
    .takeIf { it.exists() }
    ?.readLines()
    ?.map { it.trim() }
    ?.filter { it.isNotEmpty() && !it.startsWith("#") && "=" in it }
    ?.associate {
        it.substringBefore("=").trim() to
                it.substringAfter("=").trim().removeSurrounding("\"")
    }
    ?: emptyMap()

fun secret(name: String): String? =
    providers.environmentVariable(name).orNull ?: dotenv[name]

publisher {
    apiKeys {
        modrinth(secret("MODRINTH_TOKEN"))
        curseforge(secret("CURSE_TOKEN"))
    }

    modrinthID.set("PhPdCBxE")
    curseID.set("1586790")


    versionType.set("release")
    projectVersion.set("${property("mod.version")}+$mcVersion-$loader")
    displayName.set("Stargazer ${property("mod.version")} [$loader $mcVersion]")

    if (loader == "fabric") {
        modrinthDepends { required("fabric-api") }
        curseDepends { required("fabric-api") }
    }
    modrinthDepends {
        required("architectury-api")
        required("cloth-config")
        required("geckolib")
        required("starlib")
        optional("jei")
        optional("rei")
    }
    curseDepends {
        required("architectury-api")
        required("cloth-config")
        required("geckolib")
        required("starlibb")
        optional("jei")
        optional("roughly-enough-items")
    }

    gameVersions.set(listOf(mcVersion))
    changelog.set(rootProject.file("CHANGELOG.md").takeIf { it.exists() }?.readText() ?: "No changelog provided.")
    loaders.set(listOf(loader))
    curseEnvironment.set("both")

    artifact.set(
        if (tasks.names.contains("remapJar")) tasks.named("remapJar") else tasks.named("jar")
    )
}

val pocketDimensionCount = 64
val pocketDimensionDir = layout.projectDirectory.dir("src/main/resources/data/stargazer/dimension")

val generatePocketDimensions by tasks.registering {
    group = "stargazer"
    description = "Generates the 64 space_station_* dimension JSON files."

    // 让任务在目录内容变化时自动重跑
    inputs.property("count", pocketDimensionCount)
    outputs.dir(pocketDimensionDir)

    doLast {
        val dir = pocketDimensionDir.asFile
        dir.mkdirs()

        for (i in 0 until pocketDimensionCount) {
            dir.resolve("space_station_$i.json").writeText(
                """
                {
                  "type": "stargazer:space_station",
                  "generator": {
                    "type": "minecraft:flat",
                    "settings": {
                      "biome": "minecraft:the_void",
                      "lakes": false,
                      "features": false,
                      "layers": [],
                      "structure_overrides": []
                    }
                  }
                }
                """.trimIndent()
            )
        }
    }
}

tasks.named<ProcessResources>("processResources") {
    dependsOn(generatePocketDimensions)
}
