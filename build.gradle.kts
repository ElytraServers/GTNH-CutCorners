import cn.elytra.gradle.conventions.devVariant

plugins {
    id("com.gtnewhorizons.gtnhconvention")
}

repositories {
    maven("https://jitpack.io")
}

@Suppress("SpellCheckingInspection")
dependencies {
    // JSpecify
    compileOnly("org.jspecify:jspecify:1.0.0")
    // JUnit
    testImplementation(platform("org.junit:junit-bom:5.14.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Mod dependencies
    devOnlyNonPublishable(devVariant(nh.gt5Unofficial))
    devOnlyNonPublishable(devVariant(nh.galaxySpaceGtnh))
    devOnlyNonPublishable(devVariant(nh.railcraft))
    devOnlyNonPublishable(devVariant(nh.tinkersConstruct))
    devOnlyNonPublishable(devVariant(nh.newHorizonsCoreMod))
    devOnlyNonPublishable(devVariant(nh.cropsNh))
    devOnlyNonPublishable(devVariant(nh.thaumicBases))
    devOnlyNonPublishable(devVariant(nh.binnie))
    devOnlyNonPublishable(devVariant(nh.botania)) { isTransitive = false }
    devOnlyNonPublishable(devVariant(nh.vendingMachine)) { isTransitive = false }

    runtimeOnlyNonPublishable(devVariant(nh.notEnoughItems))
    runtimeOnlyNonPublishable(devVariant(nh.waila))
    runtimeOnlyNonPublishable(devVariant(nh.enderCore))
    runtimeOnlyNonPublishable(devVariant(nh.enderIo))
    runtimeOnlyNonPublishable(devVariant(nh.appleCore))
    runtimeOnlyNonPublishable(devVariant(nh.betterBuildersWands))
    runtimeOnlyNonPublishable(devVariant(nh.forestryMc))
    runtimeOnlyNonPublishable(devVariant(nh.openComputers))
    runtimeOnlyNonPublishable(devVariant(nh.universalSingularities))

    devOnlyNonPublishable("ganymedes01.etfuturum:Et-Futurum-Requiem:${nh.versions.etFuturumRequiem.get()}:dev")
    devOnlyNonPublishable("thaumcraft:Thaumcraft:1.7.10-4.2.3.5:dev") { isTransitive = false }
    devOnlyNonPublishable("com.github.ElytraServers:conditional-mixin-legacy:1.1.0:dev")
}

tasks.test {
    useJUnitPlatform()
}

tasks.jar {
    archiveVersion = provider { "${project.version}+${providers.gradleProperty("gtnhVersion").get()}" }
}

idea {
    module {
        excludeDirs.add(file("run"))
        excludeDirs.add(file("logs"))
    }
}
