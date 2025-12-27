plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.shadow)
    application
}

group = "me.epsylonix"
version = "0.1"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

tasks.shadowJar {
    application {
        mainClass.set("klox.MainKt")
    }
    archiveBaseName.set("klox")
    archiveClassifier.set("")
    archiveVersion.set("")
}