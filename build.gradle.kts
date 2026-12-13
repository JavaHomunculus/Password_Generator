plugins {
    application
}

group = "passwordgen"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

application {
    mainClass.set("passwordgen.Main")
}

tasks.jar {
    archiveFileName.set("PasswordGenerator.jar")
    manifest {
        attributes["Main-Class"] = "passwordgen.Main"
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}