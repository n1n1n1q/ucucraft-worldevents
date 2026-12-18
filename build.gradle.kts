plugins {
    id("java")
    id("xyz.jpenilla.run-paper") version "3.0.2"
}

group = "net.ucucraft"
version = "0.9.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.4.build.61-alpha")
    compileOnly("net.ucucraft:ucucraft-items:0.9.0")
    if (file("../ucucraft-countries").isDirectory) {
        compileOnly("com.ucucraft:ucucraft-countries:0.9.0")
    } else {
        compileOnly(files("libs/ucucraft-countries-0.9.0.jar"))
    }
    testImplementation("io.papermc.paper:paper-api:26.4.build.61-alpha")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
    }

    test {
        useJUnitPlatform()
    }

    processResources {
        filesMatching("paper-plugin.yml") {
            expand("version" to project.version)
        }
    }

    runServer {
        minecraftVersion("26.4")
    }
}
