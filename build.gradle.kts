plugins {
    id("java")
    id("io.qameta.allure") version "2.12.0"
}

group = "study.inno"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val aspectjAgent by configurations.creating

dependencies {
    // AspectJ для обработки аннотаций @Step
    aspectjAgent("org.aspectj:aspectjweaver:1.9.24")

    // Основные зависимости проекта
    implementation("org.seleniumhq.selenium:selenium-java:4.49.0")
    implementation("io.rest-assured:rest-assured:6.0.1")

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.10.2")
    testImplementation("org.assertj:assertj-core:3.27.3")
    testImplementation("com.codeborne:selenide:7.18.2")
    testImplementation("com.fasterxml.jackson.core:jackson-databind:2.19.2")

    // Allure
    testImplementation("io.qameta.allure:allure-junit5:2.29.0")
    testImplementation("io.qameta.allure:allure-selenide:2.29.0")
    testImplementation("io.qameta.allure:allure-rest-assured:2.29.0")

    testRuntimeOnly("org.slf4j:slf4j-simple:2.0.17")
}

tasks.test {
    useJUnitPlatform()

    // AspectJ нужен для перехвата @Step
    jvmArgs("-javaagent:${aspectjAgent.singleFile}")

    doFirst {
        println("======================== Test run start ========================")
    }

    doLast {
        println("======================== Test run end ==========================")
    }
}

// Запуск всех тестов
tasks.register("runAllTests") {
    dependsOn("test")
}

// Запуск тестов первой задачи
tasks.register<Test>("runTask1Tests") {
    dependsOn("testClasses")

    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath

    useJUnitPlatform {
        includeTags("task1")
    }

    jvmArgs("-javaagent:${aspectjAgent.singleFile}")
}


// Запуск тестов второй задачи
tasks.register<Test>("runTask2Tests") {
    dependsOn("testClasses")

    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath

    useJUnitPlatform {
        includeTags("task2")
    }
    jvmArgs("-javaagent:${aspectjAgent.singleFile}")
}

// Запуск тестов третьей задачи
tasks.register<Test>("runTask3Tests") {
    dependsOn("testClasses")

    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath

    useJUnitPlatform {
        includeTags("task3")
    }
    jvmArgs("-javaagent:${aspectjAgent.singleFile}")
}

// Сообщение после завершения тестов
tasks.register("afterTests") {
    doLast {
        println("Test run is over")
    }
}

// Настройки Allure Report
allure {
    version.set("2.29.0")

    adapter {
        frameworks {
            junit5
        }
    }
}