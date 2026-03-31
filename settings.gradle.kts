plugins {
    id("com.gradle.develocity") version("4.4.0")
}

develocity {
    buildScan {
        publishing.onlyIf { false }
        termsOfUseUrl.set("https://gradle.com/help/legal-terms-of-use")
        termsOfUseAgree.set("yes")
    }
}

rootProject.name = "temp-publishing-only-if-test"
