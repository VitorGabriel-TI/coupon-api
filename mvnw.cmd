@REM Maven Wrapper script for Windows
@REM Licensed to the Apache Software Foundation (ASF) under one or more contributor license agreements.

@IF "%__MVNW_ARG0_NAME__%"=="" (SET "MVN_CMD=mvn.cmd") ELSE (SET "MVN_CMD=%__MVNW_ARG0_NAME__%")

@SET WRAPPER_JAR="%~dp0.mvn\wrapper\maven-wrapper.jar"
@SET WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

@FOR /F "usebackq tokens=1,2 delims==" %%a IN ("%~dp0.mvn\wrapper\maven-wrapper.properties") DO (
    @IF "%%a"=="distributionUrl" SET DISTRIBUTION_URL=%%b
)

%JAVA_HOME%\bin\java.exe ^
  -classpath %WRAPPER_JAR% ^
  "-Dmaven.multiModuleProjectDirectory=%~dp0" ^
  %WRAPPER_LAUNCHER% %*
