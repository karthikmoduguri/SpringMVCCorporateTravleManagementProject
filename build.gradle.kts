plugins {
    java
    war
}

group = "com.crimsonlogic"
version = "1.0"

java {
    toolchain {
        languageVersion.set(
                JavaLanguageVersion.of(21)
        )
    }
}

repositories {
    mavenCentral()
}

dependencies {

    // =========================
    // Spring MVC
    // =========================

    implementation("org.springframework:spring-webmvc:5.3.36")
    implementation("org.springframework:spring-jdbc:5.3.36")
    implementation("org.springframework:spring-tx:5.3.36")


    // =========================
    // MyBatis
    // =========================

    implementation("org.mybatis:mybatis:3.5.19")
    implementation("org.mybatis:mybatis-spring:2.1.2")


    // =========================
    // MySQL
    // =========================

    implementation("com.mysql:mysql-connector-j:8.0.33")


    // =========================
    // Servlet / JSP
    // =========================

    compileOnly("javax.servlet:javax.servlet-api:4.0.1")
    compileOnly("javax.servlet.jsp:javax.servlet.jsp-api:2.3.3")
    implementation("javax.servlet:jstl:1.2")


    // =========================
    // Others
    // =========================

    implementation("org.slf4j:slf4j-simple:2.0.17")
    implementation("org.mindrot:jbcrypt:0.4")

    testImplementation("org.junit.jupiter:junit-jupiter:5.13.4")
}

tasks.test {
    useJUnitPlatform()
}