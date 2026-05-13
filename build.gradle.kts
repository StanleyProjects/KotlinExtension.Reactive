buildscript {
    repositories.mavenCentral()

    dependencies {
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.25")
    }
}

task<Delete>("clean") {
    delete = setOf(rootProject.buildDir)
}
