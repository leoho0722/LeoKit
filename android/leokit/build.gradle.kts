plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.vanniktech.maven.publish)
}

android {
    namespace = "io.github.leoho0722.leokit"
    compileSdk = 37
    compileSdkMinor = 2

    defaultConfig {
        minSdk = 31
        consumerProguardFiles("consumer-rules.pro")
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    testOptions {
        // Robolectric 要讀得到合併後的 manifest 與資源，才能啟動測試用的 Activity
        unitTests.isIncludeAndroidResources = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        // 函式庫的公開 API 一律明確標註，避免不小心外露內部型別
        // 註：AGP 9 內建的 Kotlin 支援沒有 KGP 的 explicitApi()，
        // 所以這個旗標會一併套用到測試原始碼，測試裡的宣告也要寫出 public。
        freeCompilerArgs.add("-Xexplicit-api=strict")
    }
}

dependencies {
    api(platform(libs.compose.bom))
    api(libs.compose.ui)
    api(libs.compose.foundation)
    api(libs.compose.material3)
    implementation(libs.androidx.core.ktx)
    compileOnly(libs.compose.ui.tooling.preview)
    debugImplementation(libs.compose.ui.tooling)
    // 測試用的空 Activity；只進 debug，不影響發佈的 release
    debugImplementation(libs.compose.ui.test.manifest)

    testImplementation(libs.junit)
    testImplementation(platform(libs.compose.bom))
    testImplementation(libs.compose.ui)
    testImplementation(libs.compose.ui.test.junit4)
    testImplementation(libs.robolectric)
}

// 依 Maven Central (Central Portal) 官方發佈規範設定：
// https://central.sonatype.org/publish/requirements/
// https://central.sonatype.org/publish/publish-portal-gradle/
// 外掛文件：https://vanniktech.github.io/gradle-maven-publish-plugin/central/
mavenPublishing {
    publishToMavenCentral(automaticRelease = true)

    val shouldSign = providers.gradleProperty("signingInMemoryKey").isPresent ||
        providers.gradleProperty("signing.keyId").isPresent ||
        providers.gradleProperty("signing.gnupg.keyName").isPresent ||
        providers.gradleProperty("requireSigning").map(String::toBoolean).getOrElse(false)
    if (shouldSign) {
        signAllPublications()
    }

    coordinates(
        groupId = providers.gradleProperty("GROUP").get(),
        artifactId = "leokit",
        version = providers.gradleProperty("VERSION_NAME").get(),
    )

    pom {
        name.set("LeoKit")
        description.set("LeoKit 跨平台設計系統的 Android Jetpack Compose 與 Material 3 實作層。")
        inceptionYear.set("2026")
        url.set("https://github.com/leoho0722/LeoKit")
        licenses {
            license {
                name.set("MIT License")
                url.set("https://github.com/leoho0722/LeoKit/blob/main/LICENSE")
                distribution.set("https://github.com/leoho0722/LeoKit/blob/main/LICENSE")
            }
        }
        developers {
            developer {
                id.set("leoho0722")
                name.set("Leo Ho")
                email.set("leo160918@gmail.com")
                url.set("https://github.com/leoho0722")
            }
        }
        scm {
            url.set("https://github.com/leoho0722/LeoKit")
            connection.set("scm:git:https://github.com/leoho0722/LeoKit.git")
            developerConnection.set("scm:git:ssh://git@github.com/leoho0722/LeoKit.git")
        }
    }
}

// 供本機驗證用的暫存 Maven 目錄，搭配 -PlocalStagingDir=<路徑> 使用。
providers.gradleProperty("localStagingDir").orNull?.let { stagingPath ->
    publishing {
        repositories {
            maven {
                name = "LocalStaging"
                url = uri(file(stagingPath))
            }
        }
    }
}
