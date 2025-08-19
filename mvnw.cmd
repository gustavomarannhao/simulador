@echo off
:: ----------------------------------------------------------------------------
:: Maven Wrapper for Windows
:: ----------------------------------------------------------------------------

setlocal

set MVNW_HOME=%~dp0
set WRAPPER_DIR=%MVNW_HOME%.mvn\wrapper
set MAVEN_WRAPPER_JAR=%WRAPPER_DIR%\maven-wrapper.jar
set MAVEN_WRAPPER_PROPERTIES=%WRAPPER_DIR%\maven-wrapper.properties

:: Ensure .mvn/wrapper dir exists
if not exist "%WRAPPER_DIR%" (
    mkdir "%WRAPPER_DIR%"
)

:: Download maven-wrapper.jar if not present
if not exist "%MAVEN_WRAPPER_JAR%" (
    echo Downloading Maven Wrapper JAR ...
    powershell -Command ^
        "Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar' -OutFile '%MAVEN_WRAPPER_JAR%'"
)

:: Check JAVA
set JAVA_EXE=java
if defined JAVA_HOME (
    set JAVA_EXE=%JAVA_HOME%\bin\java
)

:: Run Maven Wrapper
"%JAVA_EXE%" ^
  -Dmaven.multiModuleProjectDirectory="%MVNW_HOME%" ^
  -cp "%MAVEN_WRAPPER_JAR%" ^
  org.apache.maven.wrapper.MavenWrapperMain %*


endlocal
