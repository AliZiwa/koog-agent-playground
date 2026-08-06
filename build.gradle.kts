plugins {
    kotlin("jvm") version "2.2.21"
}

group = "org.aliziwa.websocket.trial"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("ai.koog:koog-agents:1.1.1")
    implementation("ai.koog:prompt-executor-llms-all:1.0.0-beta")
    implementation("ai.koog:agents-mcp:1.0.0-beta")
    implementation("ai.koog:rag-vector:1.1.1-beta")
    implementation("ai.koog:embeddings-llm:1.1.1")
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(18)
}

tasks.test {
    useJUnitPlatform()
}