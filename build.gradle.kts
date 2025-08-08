plugins {
    kotlin("jvm") version "1.9.22"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.jena:apache-jena-libs:5.5.0")
    implementation("org.slf4j:slf4j-simple:2.0.13")
}

application {
    mainClass.set("MainKt")
}

kotlin {
    jvmToolchain(17) // Jena 5.x requires Java 17+
}
